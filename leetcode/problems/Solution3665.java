package leetcode.problems;

import java.util.Arrays;

/*
3665. 统计镜子反射路径数目
给你一个 m x n 的二进制网格 grid，其中：
 grid[i][j] == 0 表示一个空格子。
 grid[i][j] == 1 表示一面镜子。
一个机器人从网格的左上角 (0, 0) 出发，想要到达右下角 (m - 1, n - 1)。它只能向 右 或向 下 移动。
如果机器人试图移入一个有镜子的格子，它会在进入该格子前被 反射：
 如果它试图向 右 移动进入镜子，它会被转向 下 方，并移动到镜子正下方的格子里。
 如果它试图向 下 移动进入镜子，它会被转向 右 方，并移动到镜子正右方的格子里。
如果这次反射会导致机器人移动到网格边界之外，则该路径被视为无效，不应被计数。
返回从 (0, 0) 到 (m - 1, n - 1) 不同的有效路径数量。
由于答案可能非常大，请将其返回对 109 + 7 取模 的结果。
注意：如果一次反射将机器人移动到一个有镜子的格子，机器人会立即再次被反射。
这次反射的方向取决于它进入该镜子的方向：如果它是向右移动进入的，它将被转向下方；如果它是向下移动进入的，它将被转向右方。
 */
class Solution3665 {
    public static void main(String[] args) {
        int[][] grid = new int[][]
                {
                        {0, 1, 0},
                        {0, 0, 1},
                        {1, 0, 0}
                };
        new Solution3665().uniquePaths(grid);
    }

    public int uniquePaths(int[][] grid) {
        int n = grid[0].length;
        int[] f0 = new int[n + 1];
        int[] f1 = new int[n + 1];
        f0[1] = f1[1] = 1;
        for (int[] row : grid) {
            for (int j = 0; j < n; j++) {
                if (row[j] == 0) {
                    f0[j + 1] = (f0[j] + f1[j + 1]) % MOD;
                    f1[j + 1] = f0[j + 1];
                } else {
                    f0[j + 1] = f1[j + 1];
                    f1[j + 1] = f0[j];
                }
            }
        }
        return f0[n];
    }

    public int uniquePaths2(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][][] f = new int[m + 1][n + 1][2];
        f[0][1][0] = f[0][1][1] = 1;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == 0) {
                    f[i + 1][j + 1][0] = (f[i + 1][j][0] + f[i][j + 1][1]) % MOD;
                    f[i + 1][j + 1][1] = f[i + 1][j + 1][0];
                } else {
                    f[i + 1][j + 1][0] = f[i][j + 1][1];
                    f[i + 1][j + 1][1] = f[i + 1][j][0];
                }
            }
        }
        return f[m][n][0];
    }

    public int uniquePaths1(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][][] memo = new int[m][n][2];
        for (int[][] mat : memo) {
            for (int[] row : mat) {
                // -1 表示没有计算过
                Arrays.fill(row, -1);
            }
        }
        return dfs(m - 1, n - 1, 0, memo, grid);
    }

    private final int MOD = 10_0000_0007;

    private int dfs(int i, int j, int k, int[][][] memo, int[][] grid) {
        if (i < 0 || j < 0) { // 出界
            return 0;
        }
        if (i == 0 && j == 0) { // 到达起点
            return i;
        }
        if (memo[i][j][k] != -1) { // 之前计算过
            return memo[i][j][k];
        }
        int res;
        if (grid[i][j] == 0) { // 没有镜子, 随便走
            res = (dfs(i, j - 1, 0, memo, grid) + dfs(i - 1, j, 1, memo, grid)) % MOD;
        } else if (k == 0) { // 从右边过来
            res = dfs(i - 1, j, 1, memo, grid); // 反射到上边
        } else { // 从下边过来
            res = dfs(i, j - 1, 0, memo, grid); // 反射到左边
        }
        return memo[i][j][k] = res; // 记忆化
    }
}
