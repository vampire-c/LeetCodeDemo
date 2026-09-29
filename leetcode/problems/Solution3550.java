package leetcode.problems;

/*
3550. 数位和等于下标的最小下标
给你一个整数数组 nums 。
返回满足 nums[i] 的数位和（每一位数字相加求和）等于 i 的 最小 下标 i 。
如果不存在满足要求的下标，返回 -1 。
 */
class Solution3550 {
    public static void main(String[] args) {
        int[] nums = {1, 3, 2};
        new Solution3550().smallestIndex(nums);
    }

    public int smallestIndex(int[] nums) {
        for (int i = 0; i < nums.length; i++) {
            int s = 0;
            for (int x = nums[i]; x > 0; x /= 10) {
                s += x % 10;
            }
            if (s == i) {
                return i;
            }
        }
        return -1;
    }
}
