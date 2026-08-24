package leetcode.problems;

import java.util.Arrays;

/*
Alice 和 Bob 玩一个游戏，两人轮流操作， Alice 先手 。
总共有 n 个石子排成一行。轮到某个玩家的回合时，如果石子的数目 大于 1 ，他将执行以下操作：
选择一个整数 x > 1 ，并且 移除 最左边的 x 个石子。
将 移除 的石子价值之 和 累加到该玩家的分数中。
将一个 新的石子 放在最左边，且新石子的值为被移除石子值之和。
当只剩下 一个 石子时，游戏结束。
Alice 和 Bob 的 分数之差 为 (Alice 的分数 - Bob 的分数) 。 Alice 的目标是 最大化 分数差，Bob 的目标是 最小化 分数差。
给你一个长度为 n 的整数数组 stones ，其中 stones[i] 是 从左边起 第 i 个石子的价值。请你返回在双方都采用 最优 策略的情况下，Alice 和 Bob 的 分数之差 。
 */
class Solution1872 {
    public static void main(String[] args) {
        int[] stones = new int[]{-1, 2, -3, 4, -5};
        new Solution1872().stoneGameVIII(stones);
    }

    public int stoneGameVIII(int[] stones) {
        int sum = 0;
        for (int x : stones) {
            sum += x;
        }
        int f = sum;
        for (int i = stones.length - 2; i > 0; i--) {
            sum -= stones[i + 1];
            f = Math.max(f, sum - f);
        }
        return f;
    }

    public int stoneGameVIII2(int[] stones) {
        int n = stones.length;
        int[] sum = new int[n];
        sum[0] = stones[0];
        for (int i = 1; i < n; i++) {
            sum[i] = sum[i - 1] + stones[i];
        }
        int[] f = new int[n];
        f[n - 1] = sum[n - 1];
        for (int i = n - 2; i > 0; i--) {
            f[i] = Math.max(f[i + 1], sum[i] - f[i + 1]);
        }
        return f[1];
    }

    public int stoneGameVIII1(int[] stones) {
        int n = stones.length;
        int[] sum = new int[n];
        sum[0] = stones[0];
        for (int i = 1; i < n; i++) {
            sum[i] = sum[i - 1] + stones[i];
        }
        int[] memo = new int[n - 1];
        Arrays.fill(memo, Integer.MAX_VALUE); // MAX_VALUE 表示该状态没有计算过
        return dfs1(1, sum, memo);
    }

    private int dfs1(int i, int[] sum, int[] memo) {
        int n = sum.length;
        if (i == n - 1) {
            return sum[n - 1];
        }
        if (memo[i] != Integer.MAX_VALUE) { // 之前计算过
            return memo[i];
        }
        int res = Math.max(dfs1(i + 1, sum, memo), sum[i] - dfs1(i + 1, sum, memo));
        return memo[i] = res; // 记忆化
    }

}
