package leetcode.problems;


import java.util.Arrays;

/*
Alice 和 Bob 两个人轮流玩一个游戏，Alice 先手。
一开始，有 n 个石子堆在一起。每个人轮流操作，正在操作的玩家可以从石子堆里拿走 任意 非零 平方数 个石子。
如果石子堆里没有石子了，则无法操作的玩家输掉游戏。
给你正整数 n ，且已知两个人都采取最优策略。如果 Alice 会赢得比赛，那么返回 True ，否则返回 False 。
 */
class Solution1510 {
    public static void main(String[] args) {
        new Solution1510().winnerSquareGame(7);
    }

    public boolean winnerSquareGame(int n) {
        boolean[] f = new boolean[n + 1];
        for (int i = 0; i < n; i++) {
            if (f[i]) {
                continue;
            }
            for (int x = 1; x * x <= n - 1; x++) {
                f[i + x * x] = true;
            }
        }
        return f[n];
    }

    public boolean winnerSquareGame2(int n) {
        boolean[] f = new boolean[n + 1];
        for (int i = 1; i <= n; i++) {
            for (int x = 1; x * x <= i; x++) {
                if (!f[i - x * x]) {
                    f[i] = true;
                    break;
                }
            }
        }
        return f[n];
    }

    public boolean winnerSquareGame1(int n) {
        int[] memo = new int[n + 1];
        Arrays.fill(memo, -1); // -1 表示该状态没有计算过
        return dfs(n, memo);
    }

    private boolean dfs(int i, int[] memo) {
        if (i == 0) {
            return false;
        }

        if (memo[i] != -1) { // 之前计算过
            return memo[i] == 1;
        }

        for (int x = 1; x * x <= i; x++) {
            if (!dfs(i - x * x, memo)) {
                memo[i] = 1; // 记忆化
                return true;
            }
        }
        memo[i] = 0; // 记忆化
        return false;
    }
}
