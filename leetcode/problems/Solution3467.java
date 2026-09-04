package leetcode.problems;

import java.util.Arrays;

/*
给你一个整数数组 nums。请你按照以下顺序 依次 执行操作，转换 nums：
将每个偶数替换为 0。
将每个奇数替换为 1。
按 非递减 顺序排序修改后的数组。
执行完这些操作后，返回结果数组。
 */
class Solution3467 {
    public static void main(String[] args) {
        int[] nums = new int[]{4, 3, 2, 1};
        new Solution3467().transformArray(nums);
    }

    public int[] transformArray(int[] nums) {
        int cnt = 0;
        for (int num : nums) {
            cnt += num % 2;
        }
        Arrays.fill(nums, 1);
        Arrays.fill(nums, 0, cnt, 0);
        return nums;
    }
}
