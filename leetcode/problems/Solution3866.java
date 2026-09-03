package leetcode.problems;

import java.util.HashMap;
import java.util.Map;

/*
给你一个整数数组 nums。
请你返回一个整数，表示 nums 中出现 恰好 一次的第一个 偶数（以数组下标最早为准）。如果不存在这样的整数，返回 -1。
如果一个整数 x 能被 2 整除，那么它就被认为是 偶数。
 */
class Solution3866 {
    public static void main(String[] args) {
        int[] nums = new int[]{3, 4, 2, 5, 4, 6};
        new Solution3866().firstUniqueEven(nums);
    }

    public int firstUniqueEven(int[] nums) {
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int num : nums) {
            if (num % 2 == 0) {
                cnt.merge(num, 1, Integer::sum);
            }
        }
        for (int num : nums) {
            if (num % 2 == 0 && cnt.get(num) == 1) {
                return num;
            }
        }
        return -1;
    }
}
