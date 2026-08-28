package leetcode.problems;

/*
给你一个整数数组 nums 。
请你将 nums 中每一个元素都替换为它的各个数位之 和 。
请你返回替换所有元素以后 nums 中的 最小 元素。
 */
class Solution3300 {
    public static void main(String[] args) {
        int[] nums = new int[]{10, 12, 13, 14};
        new Solution3300().minElement(nums);
    }

    public int minElement(int[] nums) {
        int ans = Integer.MAX_VALUE;
        for (int num : nums) {
            int sum = 0;
            while (num > 0) {
                sum += num % 10;
                num /= 10;
            }
            ans = Math.min(ans, sum);
        }
        return ans;
    }

    public int minElement1(int[] nums) {
        int ans = test(nums[0]);
        for (int i = 1; i < nums.length; i++) {
            int test = test(nums[i]);
            ans = Math.min(ans, test);
        }
        return ans;
    }

    private int test(int num) {
        int sum = 0;
        while (num > 0) {
            sum += num % 10;
            num /= 10;
        }
        return sum;
    }
}
