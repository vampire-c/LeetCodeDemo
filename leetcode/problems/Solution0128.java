package leetcode.problems;

import java.util.HashSet;
import java.util.Set;

/*
给定一个未排序的整数数组 nums ，找出数字连续的最长序列（不要求序列元素在原数组中连续）的长度。

请你设计并实现时间复杂度为 O(n) 的算法解决此问题。
 */
class Solution0128 {

    public static void main(String[] args) {
        // System.out.println(new Solution0128().longestConsecutive(new int[]{100, 4, 200, 1, 3, 2}));
        System.out.println(new Solution0128().longestConsecutive(new int[]{0, 3, 7, 2, 5, 8, 4, 6, 0, 1}));
    }

    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }
        int size = set.size();
        int res = 0;
        for (Integer x : set) {
            if (set.contains(x - 1)) {
                continue;
            }
            int y = x + 1;
            while (set.contains(y)) {
                y++;
            }
            res = Math.max(res, y - x);
            if (res * 2 >= size) {
                break;
            }
        }
        return res;
    }
}