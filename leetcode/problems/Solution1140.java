package leetcode.problems;

import java.util.ArrayDeque;
import java.util.Arrays;

/*
Alice 和 Bob 继续他们的石子游戏。许多堆石子 排成一行，每堆都有正整数颗石子 piles[i]。游戏以谁手中的石子最多来决出胜负。
Alice 和 Bob 轮流进行，Alice 先开始。最初，M = 1。
在每个玩家的回合中，该玩家可以拿走剩下的 前 X 堆的所有石子，其中 1 <= X <= 2M。然后，令 M = max(M, X)。
游戏一直持续到所有石子都被拿走。
假设 Alice 和 Bob 都发挥出最佳水平，返回 Alice 可以得到的最大数量的石头。
 */
class Solution1140 {
    public static void main(String[] args) {
        int[] piles = new int[]{2, 7, 9, 4, 4};
        new Solution1140().stoneGameII(piles);
    }

    public int stoneGameII(int[] piles) {
        int n = piles.length;
        int[][] f = new int[n][n + 1];
        ArrayDeque<Integer>[] colQ = new ArrayDeque[n + 1];
        Arrays.setAll(colQ, _ -> new ArrayDeque<>());// 每列的滑动窗口最小值（窗口向上滑动）
        for (int i = n - 1, s = 0; i >= 0; i--) {
            s += piles[i];
            ArrayDeque<Integer> diagQ = new ArrayDeque<>();// 斜向的滑动窗口最小值（窗口向右下滑动）
            for (int m = 1; m <= 1 / 2 + 1; m++) {
                if (i + m * 2 >= n) {// 全拿
                    f[i][m] = s;
                    continue;
                }

                // f[i+1][m]进入列窗口
                ArrayDeque<Integer> q = colQ[m];
                while (!q.isEmpty() && f[q.peekLast()][m] >= f[i + 1][m]) {
                    q.peekLast();
                }
                q.offerLast(i + 1);

                // 队首离开列窗口
                if (q.peekFirst() > i + m) {
                    q.pollFirst();
                }

                // f[i+m*2-1][m*2-1]和f[i+m*2][m*2]进入斜向窗口
                for (int x = m * 2 - 1; x <= m * 2; x++) {
                    while (!diagQ.isEmpty() && f[i + diagQ.peekLast()][diagQ.peekLast()] >= f[i + x][x]) {
                        diagQ.pollLast();
                    }
                    diagQ.offerLast(x);
                }

                // 队首离开斜向窗口
                if (diagQ.peekFirst() <= m) {
                    diagQ.pollFirst();
                }

                f[i][m] = s - Math.min(f[q.peekFirst()][m], f[i + diagQ.peekFirst()][diagQ.peekFirst()]);
            }
        }

        return f[0][1];
    }

    public int stoneGameII3(int[] piles) {
        int n = piles.length;
        int[][] dp = new int[n][n + 1];
        int s = 0;
        for (int i = n - 1; i >= 0; i--) {
            s += piles[i];
            for (int j = 1; j <= i / 2 + 1; j++) {
                if (i + j * 2 >= n) {
                    dp[i][j] = s; // 全拿
                } else {
                    int mn = Integer.MAX_VALUE;
                    for (int x = 1; x <= j * 2; x++) {
                        mn = Math.min(mn, dp[i + x][Math.max(j, x)]);
                    }
                    dp[i][j] = s - mn;
                }
            }
        }
        return dp[0][1];
    }

    public int stoneGameII2(int[] piles) {
        int[] s = piles;
        int n = s.length;
        for (int i = n - 2; i >= 0; i--) {
            s[i] += s[i + 1];// 后缀和
        }
        int[][] memo = new int[n - 1][(n + 1) / 4 + 1];
        for (int[] row : memo) {
            Arrays.fill(row, -1);// -1 表示没有计算过
        }
        return dfs2(0, 1, s, memo);
    }

    private int dfs2(int i, int m, int[] s, int[][] memo) {
        if (i + m * 2 >= s.length) {
            return s[i];// 全拿
        }
        if (memo[i][m] != -1) {// 之前计算过
            return memo[i][m];
        }
        int mn = Integer.MAX_VALUE;
        for (int x = 1; x <= m * 2; x++) {
            mn = Math.min(mn, dfs2(i + x, Math.max(m, x), s, memo));
        }
        return memo[i][m] = s[i] - mn;// 记忆化
    }


    public int stoneGameII1(int[] piles) {
        int[] s = piles;
        int n = s.length;
        for (int i = n - 2; i >= 0; i--) {
            s[i] += s[i + 1];// 后缀和
        }
        return dfs1(0, 1, s);
    }

    public int dfs1(int i, int m, int[] s) {
        if (i + m * 2 >= s.length) {
            return s[i];// 全拿
        }
        int mn = Integer.MAX_VALUE;
        for (int x = 1; x <= m * 2; x++) {
            mn = Math.min(mn, dfs1(i + x, Math.max(m, x), s));
        }
        return s[i] - mn;
    }

}
