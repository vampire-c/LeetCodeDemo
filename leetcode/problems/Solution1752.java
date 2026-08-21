package leetcode.problems;

/*
给你一个数组 nums 。nums 的源数组中，所有元素与 nums 相同，但按非递减顺序排列。
如果 nums 能够由源数组轮转若干位置（包括 0 个位置）得到，则返回 true ；否则，返回 false 。
源数组中可能存在 重复项 。
注意：数组 A 在轮转 x 个位置后得到长度相同的数组 B ，使得对于每一个有效的下标 i，满足 B[i] == A[(i+x) % A.length]。
 */
class Solution1752 {
    public static void main(String[] args) {
        int[] nums = new int[]{3, 4, 5, 1, 2};
        new Solution1752().check(nums);
    }

    public boolean check(int[] nums) {
        int n = nums.length;
        boolean sorted = nums[0] >= nums[n - 1];
        for (int i = 1; i < n; i++) {
            if (nums[i - 1] > nums[i]) {
                if (!sorted) {
                    return false;
                }
                sorted = false;
            }
        }
        return true;
    }

    public boolean check1(int[] nums) {
        int n = nums.length;
        boolean sorted = true;
        for (int i = 1; i < n; i++) {
            if (nums[i - 1] > nums[i]) {
                if (!sorted) {
                    return false;
                }
                sorted = false;
            }
        }
        return sorted || nums[0] >= nums[n - 1];
    }
}
