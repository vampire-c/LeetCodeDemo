package leetcode.problems;

import java.util.*;

/*
2053. 数组中第 K 个独一无二的字符串
独一无二的字符串 指的是在一个数组中只出现过 一次 的字符串。
给你一个字符串数组 arr 和一个整数 k ，请你返回 arr 中第 k 个 独一无二的字符串 。如果 少于 k 个独一无二的字符串，那么返回 空字符串 "" 。
注意，按照字符串在原数组中的 顺序 找到第 k 个独一无二字符串。
 */
class Solution2053 {
    public static void main(String[] args) {
        String[] arr = new String[]{"d", "b", "c", "b", "c", "a"};
        int k = 2;
        new Solution2053().kthDistinct(arr, k);
    }

    public String kthDistinct(String[] arr, int k) {
        Map<String, Integer> map = new HashMap<>();
        for (String s : arr) {
            map.put(s, map.getOrDefault(s, 0) + 1);
        }
        for (String s : arr) {
            if (map.get(s) == 1 && --k == 0) {
                return s;
            }
        }
        return "";
    }
}
