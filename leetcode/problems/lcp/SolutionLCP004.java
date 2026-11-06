package leetcode.problems.lcp;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
LCP 04. 覆盖
你有一块棋盘，棋盘上有一些格子已经坏掉了。你还有无穷块大小为1 * 2的多米诺骨牌，
你想把这些骨牌不重叠地覆盖在完好的格子上，请找出你最多能在棋盘上放多少块骨牌？这些骨牌可以横着或者竖着放。
输入：n, m代表棋盘的大小；broken是一个b * 2的二维数组，其中每个元素代表棋盘上每一个坏掉的格子的位置。
输出：一个整数，代表最多能在棋盘上放的骨牌数。
 */
class SolutionLCP004 {
    public static void main(String[] args) {
        int n = 2;
        int m = 3;
        int[][] broken = new int[][]{{1, 0}, {1, 1}};
        new SolutionLCP004().domino(n, m, broken);
    }

    int[][] dirs = new int[][]{{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

    public int domino(int n, int m, int[][] broken) {
        int[][] leftPoint = new int[n][m];
        boolean[][] brokenPoint = new boolean[n][m];
        for (int[] ints : broken) {
            int x = ints[0];
            int y = ints[1];
            brokenPoint[x][y] = true;
        }
        int leftCnt = 0;
        for (int i = 0; i < n; i++) {
            Arrays.fill(leftPoint[i], -1);
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (!brokenPoint[i][j] && (i + j) % 2 == 0) {
                    leftPoint[i][j] = leftCnt++;
                }
            }
        }

        List<List<Integer>> graph = new ArrayList<>();
        for (int i = 0; i < leftCnt; i++) {
            graph.add(new ArrayList<>());
        }
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (brokenPoint[i][j] || (i + j) % 2 == 1) {
                    continue;
                }
                int u = leftPoint[i][j];
                for (int[] dir : dirs) {
                    int nx = i + dir[0];
                    int ny = j + dir[1];
                    if (nx < 0 || ny < 0 || nx >= n || ny >= m || brokenPoint[nx][ny]) {
                        continue;
                    }
                    int v = nx * m + ny;
                    graph.get(u).add(v);
                }
            }
        }
        int[] match = new int[m * n];
        Arrays.fill(match, -1);
        int ans = 0;
        for (int i = 0; i < leftCnt; i++) {
            boolean[] visited = new boolean[n * m];
            if (dfs(i, graph, visited, match)) {
                ans++;
            }
        }
        return ans;

    }

    private boolean dfs(int u, List<List<Integer>> graph, boolean[] vis, int[] match) {
        for (int v : graph.get(u)) {
            if (!vis[v]) {
                vis[v] = true;
                if (match[v] == -1 || dfs(match[v], graph, vis, match)) {
                    match[v] = u;
                    return true;
                }
            }
        }
        return false;
    }




    int ret = 0;
    int max = 0;

    public int domino1(int n, int m, int[][] broken) {
        ret = 0;
        max = 0;
        int[][] map = new int[n][m];
        for (int i = 0; i < broken.length; i++) {
            int[] item = broken[i];
            map[item[0]][item[1]] = 2;
        }
        dfs1(map, 0, 0);
        return max;
    }

    private void dfs1(int[][] map, int row, int col) {
        if (row >= map.length) {
            max = Math.max(max, ret);
            return;
        }
        if (col >= map[row].length) {
            dfs1(map, row + 1, 0);
            return;
        }
        if (map[row][col] > 0) {
            dfs1(map, row, col + 1);
            return;
        }

        boolean h = false;
        if (col < map[row].length - 1 && map[row][col + 1] == 0) {
            h = true;
            map[row][col]++;
            map[row][col + 1]++;
            ret++;
            dfs1(map, row, col + 2);
            ret--;
            map[row][col]--;
            map[row][col + 1]--;
        }

        boolean v = false;
        if (row < map.length - 1 && map[row + 1][col] == 0) {
            v = true;
            map[row][col]++;
            map[row + 1][col]++;
            ret++;
            dfs1(map, row, col + 1);
            ret--;
            map[row][col]--;
            map[row + 1][col]--;
        }
        if (!h && !v) {
            dfs1(map, row, col + 2);
        }
    }
}
