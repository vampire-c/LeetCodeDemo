package leetcode.problems;

import java.util.ArrayList;

/*
4135. 到达目标单元格的最少步数
给你一个大小为 m × n 的二维整数数组 grid 和一个长度为 2 的整数数组 target，其中 target = [tr, tc] 表示目标单元格。
每个单元格 (r, c) 都有四个方向：上、下、左和右。开放方向表示可以穿过单元格在该方向上的边，封闭方向则无法通行。这些方向由一个 4 位整数掩码 grid[r][c] 定义，其中 置位 表示对应方向开放：

位下标	值	方向
    0	1	上
    1	2	右
    2	4	下
    3	8	左

你可以沿开放方向从一个单元格移动到相邻单元格。对于任意两个相邻单元格，它们的公共边在两个单元格中要么都开放，要么都封闭。
你只能从具有朝向网格外部的开放方向的边界单元格进入网格。进入网格或在相邻单元格之间移动一次，均计为 1 步。
返回到达单元格 target 所需的 最少 步数。如果无法到达，则返回 -1。
 */
class Solution4135 {
    public static void main(String[] args) {
        int[][] grid = new int[][]{{3, 12, 0}, {0, 3, 8}};
        int[] target = new int[]{1, 2};
        new Solution4135().minStepsToTarget(grid, target);
    }

    private static final int[][] dirs = {{-1, 0}, {0, 1}, {1, 0}, {0, -1}};

    public int minStepsToTarget(int[][] grid, int[] target) {
        int m = grid.length;
        int n = grid[0].length;
        boolean[][] vis = new boolean[m][n];
        ArrayList<int[]> q = new ArrayList<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int mask = grid[i][j];
                if (i == 0 && (mask & 1) > 0 ||
                        j == n - 1 && (mask & 2) > 0 ||
                        i == m - 1 && (mask & 4) > 0 ||
                        j == 0 && (mask & 8) > 0) {
                    q.add(new int[]{i, j});
                    vis[i][j] = true;
                }
            }
        }

        for (int step = 1; !q.isEmpty(); step++) {
            ArrayList<int[]> tmp = q;
            q = new ArrayList<>();
            for (int[] p : tmp) {
                int x = p[0];
                int y = p[1];
                if (x == target[0] && y == target[1]) {
                    return step;
                }
                int mask = grid[x][y];
                for (int i = 0; i < 4; i++) {
                    int nx = x + dirs[i][0];
                    int ny = y + dirs[i][1];
                    if ((mask >> i & 1) > 0 && 0 <= nx && nx < m && 0 <= ny && ny < n && !vis[nx][ny]) {
                        vis[nx][ny] = true;
                        q.add(new int[]{nx, ny});
                    }
                }
            }
        }

        return -1;

    }
}
