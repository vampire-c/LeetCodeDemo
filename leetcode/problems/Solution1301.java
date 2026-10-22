package leetcode.problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
1301. 最大得分的路径数目
给你一个正方形字符数组 board ，你从数组最右下方的字符 'S' 出发。
你的目标是到达数组最左上角的字符 'E' ，数组剩余的部分为数字字符 1, 2, ..., 9 或者障碍 'X'。
在每一步移动中，你可以向上、向左或者左上方移动，可以移动的前提是到达的格子没有障碍。
一条路径的 「得分」 定义为：路径上所有数字的和。
请你返回一个列表，包含两个整数：第一个整数是 「得分」 的最大值，第二个整数是得到最大得分的方案数，请把结果对 10^9 + 7 取余。
如果没有任何路径可以到达终点，请返回 [0, 0] 。
 */
class Solution1301 {
    public static void main(String[] args) {
        List<String> board = new ArrayList<>();
        board.add("E23");
        board.add("2X2");
        board.add("12S");
        new Solution1301().pathsWithMaxScore(board);
    }

    private final int MOD = 10_0000_0007;

    public int[] pathsWithMaxScore(List<String> board) {
        int n = board.size();
        int[][][] dp = new int[n][n][2];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                dp[i][j][0] = -1;
            }
        }
        dp[n - 1][n - 1][0] = 0;
        dp[n - 1][n - 1][1] = 1;

        for (int i = n - 1; i >= 0; i--) {
            for (int j = n - 1; j >= 0; j--) {
                if (!(i == n - 1 && j == n - 1) && board.get(i).charAt(j) != 'X') {
                    update(dp, i, j, i + 1, j, n);
                    update(dp, i, j, i, j + 1, n);
                    update(dp, i, j, i + 1, j + 1, n);
                    if (dp[i][j][0] != -1) {
                        dp[i][j][0] += (board.get(i).charAt(j) == 'E' ? 0 : board.get(i).charAt(j) - '0');
                    }

                }
            }
        }
        if (dp[0][0][0] != -1) {
            return new int[]{dp[0][0][0], dp[0][0][1] % MOD};
        }
        return new int[]{0, 0};
    }

    private void update(int[][][] dp, int x, int y, int u, int v, int n) {
        if (u >= n || v >= n || dp[u][v][0] == -1) {
            return;
        }
        if (dp[u][v][0] > dp[x][y][0]) {
            dp[x][y][0] = dp[u][v][0];
            dp[x][y][1] = dp[u][v][1];
        } else if (dp[u][v][0] == dp[x][y][0]) {
            dp[x][y][1] = (dp[x][y][1] + dp[u][v][1]) % MOD;
        }
    }


    public int[] pathsWithMaxScore2(List<String> board) {
        int n = board.get(0).length();
        int[] maxSum = new int[n + 1];
        int[] ways = new int[n + 1];
        Arrays.fill(maxSum, Integer.MIN_VALUE);
        maxSum[0] = 0;
        ways[0] = 1;
        for (String row : board) {
            // 计算 maxSum[i+1][j+1] 时, preS 表示 maxSum[i][j], preW 表示 ways[i][j]
            int preS = maxSum[0];
            int preW = ways[0];
            maxSum[0] = Integer.MIN_VALUE;
            ways[0] = 0;
            for (int j = 0; j < n; j++) {
                char ch = row.charAt(j);
                if (ch == 'X') {
                    preS = maxSum[j + 1];
                    preW = ways[j + 1];
                    maxSum[j + 1] = Integer.MIN_VALUE;
                    ways[j + 1] = 0;
                    continue;
                }
                int tmpS = maxSum[j + 1];
                int tmpW = ways[j + 1];
                // 左上,正上,正左
                int s = Math.max(Math.max(preS, maxSum[j + 1]), maxSum[j]);
                // 如果路径和相同, 则累加方案数(加法原理)
                long w = 0;
                if (preS == s) {
                    w += preW;
                }
                if (maxSum[j + 1] == s) {
                    w += ways[j + 1];
                }
                if (maxSum[j] == s) {
                    w += ways[j];
                }
                ways[j + 1] = (int) (w % MOD);
                maxSum[j + 1] = s;
                if ('1' <= ch && ch <= '9') {
                    // 加上当前格子的值
                    maxSum[j + 1] += ch - '0';
                }
                preS = tmpS;
                preW = tmpW;
            }
        }
        return maxSum[n] < 0 ? new int[]{0, 0} : new int[]{maxSum[n], ways[n]};
    }

    public int[] pathsWithMaxScore1(List<String> board) {
        int m = board.size();
        int n = board.get(0).length();
        int[][] maxSum = new int[m + 1][n + 1];
        int[][] ways = new int[m + 1][n + 1];
        for (int[] row : maxSum) {
            Arrays.fill(row, Integer.MIN_VALUE);
        }
        maxSum[0][0] = 0;
        ways[0][0] = 1;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                char ch = board.get(i).charAt(j);
                if (ch == 'X') {
                    continue;
                }
                // 左上,正上,正左
                maxSum[i + 1][j + 1] = Math.max(Math.max(maxSum[i][j], maxSum[i][j + 1]), maxSum[i + 1][j]);
                int s = maxSum[i + 1][j + 1];
                long w = 0;
                // 如果路径和相同, 则累加方案数（加法原理）
                if (maxSum[i][j] == s) {
                    w += ways[i][j];
                }
                if (maxSum[i][j + 1] == s) {
                    w += ways[i + 1][j];
                }
                if (maxSum[i + 1][j] == s) {
                    w += ways[i + 1][j];
                }
                ways[i + 1][j + 1] = (int) (w % MOD);
                if ('1' <= ch && ch <= '9') {
                    // 加上当前格子的值
                    maxSum[i + 1][j + 1] += ch - '0';
                }
            }
        }
        return maxSum[m][n] < 0 ? new int[]{0, 0} : new int[]{maxSum[m][n], ways[m][n]};
    }
}
