package leetcode.problems;

import java.util.Arrays;

/*
3727. 最大交替平方和
给你一个整数数组 nums。你可以以任意顺序 重新排列元素 。
数组 arr 的 交替得分 定义为：
 score = arr[0]2 - arr[1]2 + arr[2]2 - arr[3]2 + ...
在对 nums 重新排列后，返回其 最大可能的交替得分。
 */
class Solution3727 {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 3};
        new Solution3727().maxAlternatingSum(nums);
    }

    public long maxAlternatingSum(int[] nums) {
        long ans = 0;
        int l = nums.length;
        for (int i = 0; i < l; i++) {
            nums[i] *= nums[i];
        }
        Arrays.sort(nums);
        int n = l / 2;
        for (int i = 0; i < n; i++) {
            ans -= nums[i];
        }
        for (int i = n; i < l; i++) {
            ans += nums[i];
        }
        return ans;
    }
}
