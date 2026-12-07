package leetcode.problems;

/*
4088. 峰值与谷值的差
给你一个长度为 n 的整数数组 nums。
如果满足以下 所有 条件，则下标 i 被称为 峰值 ：
  0 < i < n - 1
  nums[i] > nums[i - 1]
  nums[i] > nums[i + 1]
如果满足以下 所有 条件，则下标 i 被称为 谷值 ：
  0 < i < n - 1
  nums[i] < nums[i - 1]
  nums[i] < nums[i + 1]
返回一个整数，表示所有峰值之和与所有谷值之和的 差值 。
 */
class Solution4088 {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 5, 2, 4, 1, 3, 0};
        new Solution4088().peakValleyDifference(nums);
    }

    public int peakValleyDifference(int[] nums) {
        int ans = 0;
        for (int i = 1; i < nums.length - 1; i++) {
            if (nums[i] > nums[i - 1] && nums[i] > nums[i + 1]) {
                ans += nums[i];
            } else if (nums[i] < nums[i - 1] && nums[i] < nums[i + 1]) {
                ans -= nums[i];
            }
        }
        return ans;
    }

    public int peakValleyDifference1(int[] nums) {
        int peak = 0;
        int valley = 0;
        for (int i = 1; i < nums.length - 1; i++) {
            int x = nums[i - 1];
            int y = nums[i];
            int z = nums[i + 1];
            if (x < y && y > z) {
                peak += y;
            } else if (x > y && y < z) {
                valley += y;
            }
        }
        return peak - valley;
    }
}
