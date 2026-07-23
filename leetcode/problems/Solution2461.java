package leetcode.problems;


import java.util.*;

/*
给你一个整数数组 nums 和一个整数 k 。请你从 nums 中满足下述条件的全部子数组中找出最大子数组和：
子数组的长度是 k，且
子数组中的所有元素 各不相同 。
返回满足题面要求的最大子数组和。如果不存在子数组满足这些条件，返回 0 。
子数组 是数组中一段连续非空的元素序列。
 */
class Solution2461 {

    public static void main(String[] args) {
        int[] ints = {1, 5, 4, 2, 9, 9, 9};
        new Solution2461().maximumSubarraySum(ints, 3);
    }

    public long maximumSubarraySum(int[] nums, int k) {
        long ans = 0;
        long sum = 0;
        Map<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < nums.length; i++) {
            // 1. 进入窗口
            sum += nums[i];
            map.merge(nums[i], 1, Integer::sum);

            int left = i - k + 1;
            if (left < 0) {
                continue;
            }

            // 2. 更新答案
            if (map.size() == k) {
                ans = Math.max(ans, sum);
            }

            // 3. 离开窗口
            int out = nums[left];
            sum -= out;
            int c = map.get(out);
            if (c > 1) {
                map.put(out, c - 1);
            } else {
                map.remove(out);
            }
        }

        return ans;
    }
}
