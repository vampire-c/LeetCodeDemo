package leetcode.problems;

import java.util.Arrays;

/*
3736. 最小操作次数使数组元素相等 III
给你一个整数数组 nums。
在一步操作中，你可以将任意单个元素 nums[i] 的值 增加 1。
返回使数组中的所有元素都 相等 所需的 最小总操作次数 。
 */
class Solution3736 {
    public static void main(String[] args) {
        int[] nums = new int[]{2, 1, 3};
        new Solution3736().minMoves(nums);
    }

    public int minMoves(int[] nums) {
        int max = 0;
        int sum = 0;
        for (int num : nums) {
            max = Math.max(max, num);
            sum += num;
        }
        return max * nums.length - sum;
    }

    public int minMoves1(int[] nums) {
        Arrays.sort(nums);
        int ans = 0;
        int max = nums[nums.length - 1];
        for (int num : nums) {
            ans += max - num;
        }
        return ans;
    }
}
