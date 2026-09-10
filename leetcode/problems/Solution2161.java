package leetcode.problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
给你一个下标从 0 开始的整数数组 nums 和一个整数 pivot 。请你将 nums 重新排列，使得以下条件均成立：
所有小于 pivot 的元素都出现在所有大于 pivot 的元素 之前 。
所有等于 pivot 的元素都出现在小于和大于 pivot 的元素 中间 。
小于 pivot 的元素之间和大于 pivot 的元素之间的 相对顺序 不发生改变。
更正式的，考虑每一对 pi，pj ，pi 是初始时位置 i 元素的新位置，pj 是初始时位置 j 元素的新位置。如果 i < j 且两个元素 都 小于（或大于）pivot，那么 pi < pj 。
请你返回重新排列 nums 数组后的结果数组。
 */
class Solution2161 {
    public static void main(String[] args) {
        int[] nums = new int[]{9, 12, 5, 10, 14, 3, 10};
        int pivot = 10;
        new Solution2161().pivotArray(nums, pivot);
    }

    public int[] pivotArray(int[] nums, int pivot) {
        List<Integer>[] g = new ArrayList[3];
        Arrays.setAll(g, _ -> new ArrayList<>());
        for (int num : nums) {
            int cmp = Integer.compare(num, pivot);
            g[cmp + 1].add(num);
        }
        int[] ans = new int[nums.length];
        int idx = 0;
        for (List<Integer> list : g) {
            for (Integer num : list) {
                ans[idx++] = num;
            }
        }
        return ans;
    }

    public int[] pivotArray1(int[] nums, int pivot) {
        List<Integer> left = new ArrayList<>();
        List<Integer> equal = new ArrayList<>();
        List<Integer> right = new ArrayList<>();
        for (int num : nums) {
            if (num < pivot) {
                left.add(num);
            } else if (num == pivot) {
                equal.add(num);
            } else {
                right.add(num);
            }
        }
        int[] ans = new int[nums.length];
        int i = 0;
        for (Integer num : left) {
            ans[i++] = num;
        }
        for (Integer num : equal) {
            ans[i++] = num;
        }
        for (Integer num : right) {
            ans[i++] = num;
        }
        return ans;
    }
}
