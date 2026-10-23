package leetcode.problems;

/*
3644. 排序排列
给你一个长度为 n 的整数数组 nums，其中 nums 是范围 [0..n - 1] 内所有数字的一个 排列 。
你可以在满足条件 nums[i] AND nums[j] == k 的情况下交换下标 i 和 j 的元素，其中 AND 表示按位与操作，k 是一个非负整数。
返回可以使数组按 非递减 顺序排序的最大值 k（允许进行任意次这样的交换）。如果 nums 已经是有序的，返回 0。
排列 是数组所有元素的一种重新排列。
 */
class Solution3644 {
    public static void main(String[] args) {
        int[] nums = new int[]{0, 3, 2, 1};
        new Solution3644().sortPermutation(nums);
    }

    public int sortPermutation(int[] nums) {
        int ans = -1;
        for (int i = 0; i < nums.length; i++) {
            int num = nums[i];
            if (i != num) {
                ans &= num;
            }
        }
        return Math.max(ans, 0);
    }
}
