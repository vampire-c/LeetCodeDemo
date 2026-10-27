package leetcode.problems;

import java.util.ArrayList;
import java.util.List;

/*
696. 计数二进制子串
给定一个字符串 s，统计并返回具有相同数量 0 和 1 的非空（连续）子字符串的数量，
并且这些子字符串中的所有 0 和所有 1 都是成组连续的。
重复出现（不同位置）的子串也要统计它们出现的次数。
 */
class Solution0696 {
    public static void main(String[] args) {
        String s = "00110011";
        new Solution0696().countBinarySubstrings(s);
    }

    public int countBinarySubstrings(String s) {
        int ptr = 0;
        int n = s.length();
        int last = 0;
        int ans = 0;
        while (ptr < n) {
            char c = s.charAt(ptr);
            int count = 0;
            while (ptr < n && s.charAt(ptr) == c) {
                ptr++;
                count++;
            }
            ans += Math.min(count, last);
            last = count;
        }
        return ans;
    }

    public int countBinarySubstrings2(String s) {
        List<Integer> counts = new ArrayList<>();
        int ptr = 0;
        int n = s.length();
        while (ptr < n) {
            char c = s.charAt(ptr);
            int count = 0;
            while (ptr < n && s.charAt(ptr) == c) {
                ptr++;
                count++;
            }
            counts.add(count);
        }
        int ans = 0;
        for (int i = 1; i < counts.size(); i++) {
            ans += Math.min(counts.get(i), counts.get(i - 1));
        }
        return ans;
    }

    public int countBinarySubstrings1(String s) {
        char[] chars = s.toCharArray();
        int n = s.length();
        int pre = 0;
        int cur = 0;
        int ans = 0;
        for (int i = 0; i < n; i++) {
            cur++;
            if (i == n - 1 || chars[i] != chars[i + 1]) {
                ans += Math.min(pre, cur);
                pre = cur;
                cur = 0;
            }
        }
        return ans;
    }
}
