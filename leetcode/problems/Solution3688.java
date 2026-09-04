package leetcode.problems;

/*
给你一个整数数组 nums。
返回数组中所有 偶数 的按位 或 运算结果。
如果 nums 中没有偶数，返回 0。
 */
class Solution3688 {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 3, 4, 5, 6};
        new Solution3688().evenNumberBitwiseORs(nums);
    }

    public int evenNumberBitwiseORs(int[] nums) {
        int ans = 0;
        for (int num : nums) {
            if (num % 2 == 0) {
                ans |= num;
            }
        }
        return ans;
    }
}
