package leetcode.problems;

import java.util.Arrays;

/*
462. 最小操作次数使数组元素相等 II
给你一个长度为 n 的整数数组 nums ，返回使所有数组元素相等需要的最小操作数。
在一次操作中，你可以使数组中的一个元素加 1 或者减 1 。
测试用例经过设计以使答案在 32 位 整数范围内。
 */
class Solution0462 {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 3};
        new Solution0462().minMoves2(nums);
    }

    public int minMoves2(int[] nums) {
        Arrays.sort(nums);
        int median = nums[nums.length / 2];
        int ans = 0;
        for (int num : nums) {
            ans += Math.abs(num - median);
        }
        return ans;
    }
}
