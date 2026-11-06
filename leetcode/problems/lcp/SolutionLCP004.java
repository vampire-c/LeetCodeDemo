package leetcode.problems.lcp;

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

    int ret = 0;
    int max = 0;

    public int domino(int n, int m, int[][] broken) {
        ret = 0;
        max = 0;
        int[][] map = new int[n][m];
        for (int i = 0; i < broken.length; i++) {
            int[] item = broken[i];
            map[item[0]][item[1]] = 2;
        }
        dfs(map, 0, 0);
        return max;
    }

    private void dfs(int[][] map, int row, int col) {
        if (row >= map.length) {
            max = Math.max(max, ret);
            return;
        }
        if (col >= map[row].length) {
            dfs(map, row + 1, 0);
            return;
        }
        if (map[row][col] > 0) {
            dfs(map, row, col + 1);
            return;
        }

        boolean h = false;
        if (col < map[row].length - 1 && map[row][col + 1] == 0) {
            h = true;
            map[row][col]++;
            map[row][col + 1]++;
            ret++;
            dfs(map, row, col + 2);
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
            dfs(map, row, col + 1);
            ret--;
            map[row][col]--;
            map[row + 1][col]--;
        }
        if (!h && !v) {
            dfs(map, row, col + 2);
        }
    }
}
