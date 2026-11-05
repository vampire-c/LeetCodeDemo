package leetcode.problems;

/*
4072. 一次删除后的最大交替子数组和
给你一个整数数组 nums。
你最多可以从 nums 中删除 一个 元素，然后在剩下数组里选一个 子数组 。
返回所选子数组的最大可能 交替和 。
子数组 是数组中连续的 非空 元素序列。
数组的 交替和 是其偶数下标处元素之和减去奇数下标处元素之和。在计算其交替和之前，所选子数组会从 0 开始重新编下标。
 */
class Solution4072 {
    public static void main(String[] args) {
        int[] nums = new int[]{5, -5, 1};
        new Solution4072().maxAlternatingSum(nums);
    }

    public long maxAlternatingSum(int[] nums) {
        final long NEG_INF = Long.MIN_VALUE / 2;
        long f00 = NEG_INF;
        long f01 = NEG_INF;
        long f10 = NEG_INF;
        long f11 = NEG_INF;
        long ans = NEG_INF;
        for (int i = nums.length - 1; i >= 0; i--) {
            int x = nums[i];
            long newF10 = Math.max(f11 + x, f00);
            long newF11 = Math.max(f10 - x, f01);
            f10 = newF10;
            f11 = newF11;

            long newF00 = Math.max(f01, 0) + x;
            long newF01 = Math.max(f00, 0) - x;
            f00 = newF00;
            f01 = newF01;

            ans = Math.max(ans, Math.max(f00, f10));
        }
        return ans;
    }

    public long maxAlternatingSum2(int[] nums) {
        int n = nums.length;
        long[][][] f = new long[n + 1][2][2];
        for (long[][] mat : f) {
            mat[0][0] = mat[0][1] = mat[1][0] = mat[1][1] = Long.MIN_VALUE / 2;
        }

        long ans = Long.MIN_VALUE;
        for (int i = n - 1; i >= 0; i--) {
            int x = nums[i];
            f[i][0][0] = Math.max(f[i + 1][0][1], 0) + x;
            f[i][0][1] = Math.max(f[i + 1][0][0], 0) - x;
            f[i][1][0] = Math.max(f[i + 1][1][1] + x, f[i + 1][0][0]);
            f[i][1][1] = Math.max(f[i + 1][1][0] - x, f[i + 1][0][1]);
            ans = Math.max(ans, Math.max(f[i][0][0], f[i][1][0]));
        }
        return ans;
    }

    public long maxAlternatingSum1(int[] nums) {
        int n = nums.length;
        long[][][] memo = new long[n][2][2];
        for (long[][] mat : memo) {
            mat[0][0] = mat[0][1] = mat[1][0] = mat[1][1] = Long.MIN_VALUE;
        }

        long ans = Long.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            ans = Math.max(ans, Math.max(dfs(i, 0, 0, nums, memo), dfs(i, 1, 0, nums, memo)));
        }
        return ans;
    }

    private long dfs(int i, int j, int rev, int[] nums, long[][][] memo) {
        if (i == nums.length) {
            return Long.MIN_VALUE / 2;
        }
        if (memo[i][j][rev] != Long.MIN_VALUE) {
            return memo[i][j][rev];
        }
        int x = rev == 0 ? nums[i] : -nums[i];
        if (j == 0) {
            return memo[i][j][rev] = Math.max(dfs(i + 1, 0, rev ^ 1, nums, memo), 0) + x;
        }
        return memo[i][j][rev] = Math.max(dfs(i + 1, 1, rev ^ 1, nums, memo) + x, dfs(i + 1, 0, rev, nums, memo));
    }
}
