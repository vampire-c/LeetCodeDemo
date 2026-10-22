package leetcode.problems;

import java.util.*;

/*
3286. 穿越网格图的安全路径
给你一个 m x n 的二进制矩形 grid 和一个整数 health 表示你的健康值。
你开始于矩形的左上角 (0, 0) ，你的目标是矩形的右下角 (m - 1, n - 1) 。
你可以在矩形中往上下左右相邻格子移动，但前提是你的健康值始终是 正数 。
对于格子 (i, j) ，如果 grid[i][j] = 1 ，那么这个格子视为 不安全 的，会使你的健康值减少 1 。
如果你可以到达最终的格子，请你返回 true ，否则返回 false 。
注意 ，当你在最终格子的时候，你的健康值也必须为 正数 。
 */
class Solution3286 {
    public static void main(String[] args) {
        List<Integer> grid1 = new ArrayList<>();
        grid1.add(0);
        grid1.add(1);
        grid1.add(1);
        grid1.add(0);
        grid1.add(0);
        grid1.add(0);

        List<Integer> grid2 = new ArrayList<>();
        grid2.add(1);
        grid2.add(0);
        grid2.add(1);
        grid2.add(0);
        grid2.add(0);
        grid2.add(0);

        List<Integer> grid3 = new ArrayList<>();
        grid3.add(0);
        grid3.add(1);
        grid3.add(1);
        grid3.add(1);
        grid3.add(0);
        grid3.add(1);

        List<Integer> grid4 = new ArrayList<>();
        grid4.add(0);
        grid4.add(0);
        grid4.add(1);
        grid4.add(0);
        grid4.add(1);
        grid4.add(0);

        List<List<Integer>> grid = new ArrayList<>();
        grid.add(grid1);
        grid.add(grid2);
        grid.add(grid3);
        grid.add(grid4);

        int health = 3;
        new Solution3286().findSafeWalk(grid, health);
    }

    private static final int[][] DIRS = new int[][]{{0, -1}, {0, 1}, {-1, 0}, {1, 0}};

    public boolean findSafeWalk(List<List<Integer>> grid, int health) {
        int m = grid.size();
        int n = grid.get(0).size();
        Integer[][] a = new Integer[m][];
        int[][] dis = new int[m][n];
        for (int i = 0; i < m; i++) {
            a[i] = grid.get(i).toArray(Integer[]::new);
            Arrays.fill(dis[i], Integer.MAX_VALUE);
        }

        dis[0][0] = a[0][0];
        Deque<int[]> q = new ArrayDeque<>();
        q.addFirst(new int[]{0, 0});
        while (true) {
            int[] p = q.pollFirst();
            int i = p[0];
            int j = p[1];
            if (dis[i][j] >= health) {
                return false;
            }
            if (i == m - 1 && j == n - 1) {
                return true;
            }
            for (int[] d : DIRS) {
                int x = i + d[0];
                int y = j + d[1];
                if (0 <= x && x < m && 0 <= y && y < n) {
                    int cost = a[x][y];
                    if (dis[i][j] + cost < dis[x][y]) {
                        dis[x][y] = dis[i][j] + cost;
                        if (cost == 0) {
                            q.addFirst(new int[]{x, y});
                        } else {
                            q.addLast(new int[]{x, y});
                        }
                    }
                }
            }
        }
    }

    public boolean findSafeWalk1(List<List<Integer>> grid, int health) {
        int m = grid.size();
        int n = grid.get(0).size();
        Integer[][] a = new Integer[m][];
        int[][] dis = new int[m][n];
        for (int i = 0; i < m; i++) {
            a[i] = grid.get(i).toArray(Integer[]::new);
            Arrays.fill(dis[i], Integer.MAX_VALUE);
        }

        dis[0][0] = a[0][0];
        Deque<int[]> q = new ArrayDeque<>();
        q.addFirst(new int[]{0, 0});
        while (!q.isEmpty()) {
            int[] p = q.pollFirst();
            int i = p[0];
            int j = p[1];
            for (int[] d : DIRS) {
                int x = i + d[0];
                int y = j + d[1];
                if (0 <= x && x < m && 0 <= y && y < n) {
                    int cost = a[x][y];
                    if (dis[i][j] + cost < dis[x][y]) {
                        dis[x][y] = dis[i][j] + cost;
                        if (cost == 0) {
                            q.addFirst(new int[]{x, y});
                        } else {
                            q.addLast(new int[]{x, y});
                        }
                    }
                }
            }
        }
        return dis[m - 1][n - 1] < health;
    }
}
