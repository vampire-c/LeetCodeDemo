package leetcode.problems;

import java.util.Arrays;

/*
746. 使用最小花费爬楼梯
给你一个整数数组 cost ，其中 cost[i] 是从楼梯第 i 个台阶向上爬需要支付的费用。
一旦你支付此费用，即可选择向上爬 一个 或者 两个 台阶。
你可以选择从下标为 0 或下标为 1 的台阶开始爬楼梯。
请你计算并返回达到楼梯顶部的 最低 花费，即最后一步之后的那个位置（下标 cost.length）。
 */
class Solution0746 {
    public static void main(String[] args) {
        int[] cost = new int[]{1, 100, 1, 1, 1, 100, 1, 1, 100, 1};
        new Solution0746().minCostClimbingStairs(cost);
    }

    public int minCostClimbingStairs(int[] cost) {
        int f0 = 0;
        int f1 = 0;
        for (int i = 1; i < cost.length; i++) {
            int newF = Math.min(f1 + cost[i], f0 + cost[i - 1]);
            f0 = f1;
            f1 = newF;
        }
        return f1;
    }

    public int minCostClimbingStairs3(int[] cost) {
        int n = cost.length;
        int[] f = new int[n + 1];
        for (int i = 2; i <= n; i++) {
            f[i] = Math.min(f[i - 1] + cost[i - 1], f[i - 2] + cost[i - 2]);
        }
        return f[n];
    }

    public int minCostClimbingStairs2(int[] cost) {
        int n = cost.length;
        int[] memo = new int[n + 1];
        Arrays.fill(memo, -1);
        return dfs(n, memo, cost);
    }

    private int dfs(int i, int[] memo, int[] cost) {
        if (i <= 1) {
            return 0;
        }
        if (memo[i] != -1) {
            return memo[i];
        }
        int res1 = dfs(i - 1, memo, cost) + cost[i - 1];
        int res2 = dfs(i - 2, memo, cost) + cost[i - 2];
        return memo[i] = Math.min(res1, res2);
    }


    public int minCostClimbingStairs1(int[] cost) {
        int n = cost.length;
        return dfs1(n, cost);
    }

    private int dfs1(int i, int[] cost) {
        if (i <= 1) {
            return 0;
        }
        int res1 = dfs1(i - 1, cost) + cost[i - 1];
        int res2 = dfs1(i - 2, cost) + cost[i - 2];
        return Math.min(res1, res2);
    }
}
