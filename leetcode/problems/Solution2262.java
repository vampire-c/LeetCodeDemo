package leetcode.problems;

import java.util.Arrays;

/*
2262. 字符串的总引力
字符串的 引力 定义为：字符串中 不同 字符的数量。
例如，"abbca" 的引力为 3 ，因为其中有 3 个不同字符 'a'、'b' 和 'c' 。
给你一个字符串 s ，返回 其所有子字符串的总引力 。
子字符串 定义为：字符串中的一个连续字符序列。
 */
class Solution2262 {
    public static void main(String[] args) {
        String s = "abbca";
        new Solution2262();
    }

    public long appealSum(String s) {
        int[] last = new int[26];
        Arrays.fill(last, -1);
        int n = s.length();
        long ans = 0;
        int f = 0;
        for (int i = 0; i < n; i++) {
            int ch = s.charAt(i) - 'a';
            f += i - last[ch];
            ans += f;
            last[ch] = i;
        }
        return ans;
    }

    public long appealSum1(String s) {
        int[] last = new int[26];
        Arrays.fill(last, -1);
        int n = s.length();
        long ans = 0;
        for (int i = 0; i < n; i++) {
            int ch = s.charAt(i) - 'a';
            ans += (long) (i - last[ch]) * (n - i);
            last[ch] = i;
        }
        return ans;
    }
}
