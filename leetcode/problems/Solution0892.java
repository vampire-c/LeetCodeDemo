package leetcode.problems;

/*
给你一个 n * n 的网格 grid ，上面放置着一些 1 x 1 x 1 的正方体。每个值 v = grid[i][j] 表示 v 个正方体叠放在对应单元格 (i, j) 上。
放置好正方体后，任何直接相邻的正方体都会互相粘在一起，形成一些不规则的三维形体。
请你返回最终这些形体的总表面积。
注意：每个形体的底面也需要计入表面积中。
 */
class Solution0892 {
    public static void main(String[] args) {
        int[][] grid = new int[][]{{1, 1, 1}, {1, 0, 1}, {1, 1, 1}};
        new Solution0892().surfaceArea(grid);
    }

    public int surfaceArea(int[][] grid) {
        int[] dr = new int[]{0, 1, 0, -1};
        int[] dc = new int[]{1, 0, -1, 0};

        int l = grid.length;
        int ans = 0;

        for (int i = 0; i < l; i++) {
            for (int j = 0; j < l; j++) {
                if (grid[i][j] > 0) {
                    ans += 2;
                    for (int k = 0; k < 4; k++) {
                        int nr = i + dr[k];
                        int nc = j + dc[k];
                        int nv = 0;
                        if (0 <= nr && nr < l && 0 <= nc && nc < l) {
                            nv = grid[nr][nc];
                        }
                        ans += Math.max(grid[i][j] - nv, 0);
                    }
                }
            }
        }

        return ans;
    }

}
