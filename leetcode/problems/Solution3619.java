package leetcode.problems;

/*
3619. 总价值可以被 K 整除的岛屿数目
给你一个 m x n 的矩阵 grid 和一个正整数 k。一个 岛屿 是由 正 整数（表示陆地）组成的，并且陆地间 四周 连通（水平或垂直）。
一个岛屿的总价值是该岛屿中所有单元格的值之和。
返回总价值可以被 k 整除 的岛屿数量。
 */
class Solution3619 {
    public static void main(String[] args) {
        int[][] grid = {
                {0, 2, 1, 0, 0},
                {0, 5, 0, 0, 5},
                {0, 0, 1, 0, 0},
                {0, 1, 4, 7, 0},
                {0, 2, 0, 0, 8}
        };
        int k = 5;
        new Solution3619().countIslands(grid, k);
    }

    private static final int[][] DIRS = {{0, -1}, {0, 1}, {-1, 0}, {1, 0}};

    public int countIslands(int[][] grid, int k) {
        int m = grid.length;
        int n = grid[0].length;
        int ans = 0;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] > 0 && dfs(i, j, grid) % k == 0) {
                    ans++;
                }
            }
        }
        return ans;
    }

    private long dfs(int i, int j, int[][] grid) {
        long res = grid[i][j];
        grid[i][j] = 0;
        for (int[] d : DIRS) {
            int x = i + d[0];
            int y = j + d[1];
            if (0 <= x && x < grid.length && 0 <= y && y < grid[x].length && grid[x][y] > 0) {
                res += dfs(x, y, grid);
            }
        }
        return res;
    }


}
