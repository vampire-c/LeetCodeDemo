package leetcode.problems;

/*
给你一个长度为 n 的整数数组 nums 和一个整数 k。
对于每个下标 i，定义它的 不稳定值 为 max(nums[0..i - 1]) - min(nums[i..n - 1])。
换句话说：
max(nums[0..i - 1]) 表示从下标 0 到下标 i - 1 的元素中的 最大值 。
min(nums[i..n - 1]) 表示从下标 i 到下标 n - 1 的元素中的 最小值 。
如果某个下标 i 的不稳定值 小于等于 k，则称该下标为 稳定下标 。
返回 最小 的稳定下标。如果不存在这样的下标，则返回 -1。
 */
class Solution3903 {
    public static void main(String[] args) {
        int[] nums = new int[]{5, 0, 1, 4};
        int k = 3;
        new Solution3903().firstStableIndex(nums, k);
    }

    public int firstStableIndex(int[] nums, int k) {
        int n = nums.length;
        int[] min = new int[n];
        min[n - 1] = nums[n - 1];
        for (int i = n - 2; i >= 0; i--) {
            min[i] = Math.min(min[i + 1], nums[i]);
        }
        int max = 0;
        for (int i = 0; i < n; i++) {
            max = Math.max(max, nums[i]);
            if (max - min[i] <= k) {
                return i;
            }
        }
        return -1;
    }

    public int firstStableIndex1(int[] nums, int k) {
        int ans = -1;
        int max = nums[0];
        int min = Integer.MAX_VALUE;
        for (int i = 1; i < nums.length; i++) {
            min = Math.min(min, nums[i]);
        }
        for (int i = 0; i < nums.length; i++) {
            if (max - min <= k) {
                return i;
            }
            max = Math.max(max, nums[i]);
            if (nums[i] == min) {
                min = Integer.MAX_VALUE;
                for (int j = i + 1; j < nums.length; j++) {
                    min = Math.min(min, nums[j]);
                }
            }
        }
        return ans;
    }
}
