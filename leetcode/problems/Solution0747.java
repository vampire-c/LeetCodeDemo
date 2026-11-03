package leetcode.problems;

/*
747. 至少是其他数字两倍的最大数
给你一个整数数组 nums ，其中总是存在 唯一的 一个最大整数 。
请你找出数组中的最大元素并检查它是否 至少是数组中每个其他数字的两倍 。如果是，则返回 最大元素的下标 ，否则返回 -1 。
 */
class Solution0747 {
    public static void main(String[] args) {
        // int[] nums = new int[]{3, 6, 1, 0};
        int[] nums = new int[]{1, 2, 3, 4};
        new Solution0747().dominantIndex(nums);
    }

    public int dominantIndex(int[] nums) {
        int max1 = 0;
        int max2 = 0;
        int index = -1;
        for (int i = 0; i < nums.length; i++) {
            if (nums[i] > max1) {
                max2 = max1;
                max1 = nums[i];
                index = i;
            } else if (nums[i] > max2) {
                max2 = nums[i];
            }
        }
        return max1 >= max2 * 2 ? index : -1;
    }

    public int dominantIndex1(int[] nums) {
        int l = nums.length;
        int max = 0;
        int maxIndex = -1;
        for (int i = 0; i < l; i++) {
            if (nums[i] > max) {
                max = nums[i];
                maxIndex = i;
            }
        }
        for (int i = 0; i < l; i++) {
            if (max >= nums[i] * 2 || nums[i] == max) {
            } else {
                return -1;
            }
        }
        return maxIndex;
    }

}
