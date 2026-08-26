package leetcode.problems;

import java.util.HashSet;
import java.util.Set;

/*
给你一个整数数组 nums 和一个整数 k，请返回从 nums 中缺失的、最小的正整数 k 的倍数。
倍数 指能被 k 整除的任意正整数。
 */
class Solution3718 {
    public static void main(String[] args) {
        int[] nums = new int[]{8, 2, 3, 4, 6};
        new Solution3718().missingMultiple(nums, 2);
    }

    public int missingMultiple(int[] nums, int k) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        for (int i = k; ; i += k) {
            if (!set.contains(i)) {
                return i;
            }
        }
    }
}
