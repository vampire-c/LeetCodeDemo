package leetcode.problems;

import java.util.HashSet;
import java.util.Set;

/*
4145. 统计恰好两端等值子数组数目
给你一个整数数组 nums。
如果一个 子数组 的第一个元素和最后一个元素 相等，且该值在子数组中 恰好出现两次，则称该子数组为 有效的。
返回 nums 中 有效子数组 的数量。
子数组 是数组中连续且 非空 的元素序列。
 */
class Solution4145 {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 1, 2, 1};
        new Solution4145().countSubarrays(nums);
    }

    public int countSubarrays(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        return nums.length - set.size();
    }
}
