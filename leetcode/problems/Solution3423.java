package leetcode.problems;

/*
给你一个 循环 数组 nums ，请你找出相邻元素之间的 最大 绝对差值。
注意：一个循环数组中，第一个元素和最后一个元素是相邻的。

 */
class Solution3423 {
    public static void main(String[] args) {
        int[] ints = new int[]{1, 2, 4};
        new Solution3423().maxAdjacentDistance(ints);
    }

    public int maxAdjacentDistance(int[] nums) {
        int l = nums.length;
        int ans = Math.abs(nums[0] - nums[l - 1]);
        for (int i = 0; i < l - 1; i++) {
            ans = Math.max(ans, Math.abs(nums[i] - nums[i + 1]));
        }
        return ans;
    }
}

