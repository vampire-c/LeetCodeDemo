package leetcode.problems;


import java.util.*;

/*
给你一个整数数组 nums ，数组由若干 互不相同 的整数组成。
数组 nums 原本包含了某个范围内的 所有整数 。但现在，其中可能 缺失 部分整数。
该范围内的 最小 整数和 最大 整数仍然存在于 nums 中。
返回一个 有序 列表，包含该范围内缺失的所有整数，并 按从小到大排序。如果没有缺失的整数，返回一个 空 列表。
 */
class Solution3731 {
    public static void main(String[] args) {
        int[] ints = {1, 4, 2, 5};
        new Solution3731().findMissingElements(ints);
    }

    public List<Integer> findMissingElements(int[] nums) {
        int min = Integer.MAX_VALUE;
        int max = Integer.MIN_VALUE;
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            min = Math.min(min, num);
            max = Math.max(max, num);
            set.add(num);
        }
        List<Integer> ans = new ArrayList<>();
        for (int i = min; i < max; i++) {
            if (!set.contains(i)) {
                ans.add(i);
            }
        }
        return ans;
    }

    public List<Integer> findMissingElements1(int[] nums) {
        List<Integer> ans = new ArrayList<>();
        Arrays.sort(nums);
        int min = nums[0];
        for (int num : nums) {
            while (true) {
                if (num == min) {
                    min++;
                    break;
                } else {
                    ans.add(min);
                    min++;
                }
            }
        }
        return ans;
    }
}
