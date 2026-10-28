package leetcode.problems;

/*
3882. 网格图中最小异或路径
给你一个大小为 m * n 的二维整数数组 grid。
你从 左上角 的单元格 (0, 0) 出发，想要到达 右下角 的单元格 (m - 1, n - 1)。
在每一步中，你 可以 向右或向下 移动。
路径的 代价 定义为该路径上所有单元格（包括 起点和终点）的值的 按位异或。
返回从 (0, 0) 到 (m - 1, n - 1) 的所有有效路径中 最小 的可能异或值。
 */
class Solution3882 {
    public static void main(String[] args) {
        int[][] grid = new int[][]{{1, 2}, {3, 4}};
        new Solution3882().minCost(grid);
    }

    private int ans = Integer.MAX_VALUE;

    public int minCost(int[][] grid) {
        int m = grid.length;
        int n = grid[0].length;

        // 异或和不会超过所有元素的 OR
        int orAll = 0;
        for (int[] row : grid) {
            for (int i : row) {
                orAll |= i;
            }
        }

        boolean[][][] vis = new boolean[m][n][orAll + 1];
        dfs(m - 1, n - 1, 0, grid, vis);
        return ans;
    }

    private void dfs(int i, int j, int xor, int[][] grid, boolean[][][] vis) {
        // 最优性剪枝: 如果答案已经最小(等于0), 那么不再搜索
        if (ans == 0 || i < 0 || j < 0 || vis[i][j][xor]) {
            return;
        }
        vis[i][j][xor] = true;
        xor ^= grid[i][j];
        if (i == 0 && j == 0) {
            ans = Math.min(ans, xor);
            return;
        }
        dfs(i - 1, j, xor, grid, vis);
        dfs(i, j - 1, xor, grid, vis);
    }
}
