package leetcode.problems;

/*
4097. 合并整数后的最小值
给你一个长度为偶数 n 的整数数组 nums。
你需要将 nums 中的元素两两合并：将 nums[0] 与 nums[1] 合并，将 nums[2] 与 nums[3] 合并，
依此类推，直到将 nums[n - 2] 与 nums[n - 1] 合并。
返回所有合并后得到的整数中的最小值。
合并两个整数，是指将第二个整数的所有十进制数位拼接在第一个整数的所有十进制数位之后。
 */
class Solution4097 {
    public static void main(String[] args) {
        int[] nums = new int[]{23, 55, 42, 21};
        new Solution4097().minMergedInteger(nums);
    }

    public int minMergedInteger(int[] nums) {
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < nums.length; i += 2) {
            int x1 = nums[i];
            int x2 = nums[i + 1];
            for (int j = x2; j > 0; j /= 10) {
                x1 *= 10;
            }
            min = Math.min(min, x1 + x2);
        }
        return min;
    }

    public int minMergedInteger1(int[] nums) {
        int min = Integer.MAX_VALUE;
        for (int i = 0; i < nums.length; i += 2) {
            String s = String.valueOf(nums[i]) + String.valueOf(nums[i + 1]);
            min = Math.min(min, Integer.parseInt(s));
        }
        return min;
    }
}
