package leetcode.problems;

/*
2088. 统计农场中肥沃金字塔的数目
有一个 矩形网格 状的农场，划分为 m 行 n 列的单元格。每个格子要么是 肥沃的 （用 1 表示），要么是 贫瘠 的（用 0 表示）。网格图以外的所有与格子都视为贫瘠的。
农场中的 金字塔 区域定义如下：
区域内格子数目 大于 1 且所有格子都是 肥沃的 。
金字塔 顶端 是这个金字塔 最上方 的格子。金字塔的高度是它所覆盖的行数。令 (r, c) 为金字塔的顶端且高度为 h ，那么金字塔区域内包含的任一格子 (i, j) 需满足 r <= i <= r + h - 1 且 c - (i - r) <= j <= c + (i - r) 。
一个 倒金字塔 类似定义如下：
区域内格子数目 大于 1 且所有格子都是 肥沃的 。
倒金字塔的 顶端 是这个倒金字塔 最下方 的格子。倒金字塔的高度是它所覆盖的行数。令 (r, c) 为金字塔的顶端且高度为 h ，那么金字塔区域内包含的任一格子 (i, j) 需满足 r - h + 1 <= i <= r 且 c - (r - i) <= j <= c + (r - i) 。
下图展示了部分符合定义和不符合定义的金字塔区域。黑色区域表示肥沃的格子。

给你一个下标从 0 开始且大小为 m x n 的二进制矩阵 grid ，它表示农场，请你返回 grid 中金字塔和倒金字塔的 总数目 。
 */
class Solution2088 {
    public static void main(String[] args) {
        int[][] grid = new int[][]{{0, 1, 1, 0}, {1, 1, 1, 1}};
        new Solution2088().countPyramids(grid);
    }

    public int countPyramids(int[][] grid) {
        int ans = solve(grid);
        reverse(grid);
        ans += solve(grid);
        return ans;
    }

    private int solve(int[][] grid) {
        int n = grid[0].length;
        int[] f = new int[n + 2];
        int ans = 0;
        for (int[] row : grid) {
            int pre = 0;
            for (int j = 0; j < n; j++) {
                if (row[j] > 0) {
                    int tmp = f[j + 1];
                    f[j + 1] = Math.min(Math.min(pre, f[j + 1]), f[j + 2]) + 1;
                    ans += f[j + 1] - 1;
                    pre = tmp;
                } else {
                    pre = f[j + 1];

                }
            }
        }
        return ans;
    }


    public int countPyramids2(int[][] grid) {
        int ans = solve2(grid);
        reverse(grid);
        ans += solve2(grid);
        return ans;
    }

    private int solve2(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] f = new int[m + 1][n + 2];
        int ans = 0;
        for (int i = m - 1; i >= 0; i--) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] > 0) {
                    f[i][j + 1] = Math.min(Math.min(f[i + 1][j], f[i + 1][j + 1]), f[i + 1][j + 2]) + 1;
                    ans += f[i][j + 1] - 1;
                }
            }
        }
        return ans;
    }


    public int countPyramids1(int[][] grid) {
        int ans = solve1(grid);
        reverse(grid);
        ans += solve1(grid);
        return ans;
    }

    private int solve1(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;
        int[][] memo = new int[m][n];
        int ans = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                ans += Math.max(dfs1(i, j, grid, memo) - 1, 0);
            }
        }
        return ans;
    }

    private int dfs1(int i, int j, int[][] grid, int[][] memo) {
        if (i == grid.length || j < 0 || j == grid[i].length || grid[i][j] == 0) {
            return 0;
        }
        if (memo[i][j] > 0) {
            return memo[i][j];
        }
        int res1 = dfs1(i + 1, j - 1, grid, memo);
        int res2 = dfs1(i + 1, j, grid, memo);
        int res3 = dfs1(i + 1, j + 1, grid, memo);
        return memo[i][j] = Math.min(Math.min(res1, res2), res3) + 1;
    }


    private void reverse(int[][] grid) {
        for (int l = 0, r = grid.length - 1; l < r; l++, r--) {
            int[] tmp = grid[l];
            grid[l] = grid[r];
            grid[r] = tmp;
        }
    }

}
