package leetcode.problems;

import java.util.Arrays;

/*
给你一个整数数组 nums，请你选择数组的两个不同下标 i 和 j，使 (nums[i]-1)*(nums[j]-1) 取得最大值。
请你计算并返回该式的最大值。
 */
class Solution1464 {
    public static void main(String[] args) {
        int[] nums = {3, 4, 5, 2, 1, 4, 10};
        new Solution1464().maxProduct(nums);
    }

    public int maxProduct(int[] nums) {
        if (nums[0] < nums[1]) {
            nums[0] = nums[0] ^ nums[1];
            nums[1] = nums[0] ^ nums[1];
            nums[0] = nums[0] ^ nums[1];
        }
        for (int i = 2; i < nums.length; i++) {
            if (nums[i] > nums[0]) {
                nums[1] = nums[0];
                nums[0] = nums[i];
            } else if (nums[i] > nums[1]) {
                nums[1] = nums[i];
            }
        }
        return (nums[0] - 1) * (nums[1] - 1);
    }

    public int maxProduct2(int[] nums) {
        int max1 = 0;
        int max2 = 0;
        for (int num : nums) {
            if (num > max1) {
                max2 = max1;
                max1 = num;
            } else if (num > max2) {
                max2 = num;
            }
        }
        return (max1 - 1) * (max2 - 1);
    }

    public int maxProduct1(int[] nums) {
        Arrays.sort(nums);
        int l = nums.length;
        return (nums[l - 1] - 1) * (nums[l - 2] - 1);
    }
}
