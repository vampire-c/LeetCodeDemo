package leetcode.problems;


import java.util.Arrays;

class Solution1510 {
    public static void main(String[] args) {
        new Solution1510().winnerSquareGame(7);
    }

    public boolean winnerSquareGame(int n) {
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
