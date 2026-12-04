package leetcode.problems;

import java.util.Arrays;

/*
4123. 删除数组的最小代价
给你一个整数数组 nums。
每次操作，你可以从当前数组中任选一个长度 至少为 2 的 子数组，并将其删除。该操作的代价为所选子数组的 首尾 元素之和。
每次操作后，将剩余元素按原有顺序拼接起来。
返回删除 整个 数组所需的 最小 总代价。
子数组 是数组中一段连续且 非空 的元素序列。
 */
class Solution4123 {
    public static void main(String[] args) {
        int[] nums = new int[]{2, -7, 3, -5};
        new Solution4123().minCost(nums);
    }

    public long minCost(int[] nums) {
        long f0 = 0;
        long f1 = Long.MAX_VALUE / 2;

        for (int i = 1; i < nums.length - 1; i++) {
            int x = nums[i];
            long newF0 = Math.min(f0, f1 + x);
            f1 = Math.min(f1, f0 + x);
            f0 = newF0;
        }
        return nums[0] + nums[nums.length - 1] + f0;
    }

    public long minCost2(int[] nums) {
        int l = nums.length;
        long ans = nums[0] + nums[l - 1];
        int neg = 0;
        int maxNeg = Integer.MIN_VALUE;
        int minNonNeg = Integer.MAX_VALUE;

        for (int i = 1; i < l - 1; i++) {
            int num = nums[i];
            if (num < 0) {
                ans += num;
                neg++;
                maxNeg = Math.max(maxNeg, num);
            } else {
                minNonNeg = Math.min(minNonNeg, num);
            }
        }

        if (neg % 2 > 0) {
            ans += maxNeg + minNonNeg < 0 ? minNonNeg : -maxNeg;
        }
        return ans;
    }

    public long minCost1(int[] nums) {
        int l = nums.length;
        Arrays.sort(nums);
        long ans = nums[0] + nums[l - 1];
        for (int i = 2; i < l - 1 && nums[i - 1] + nums[i] < 0; i += 2) {
            ans += nums[i - 1] + nums[i];
        }
        return ans;
    }
}
