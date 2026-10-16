package leetcode.problems;

import java.util.Arrays;

/*
给定一个字符串 s，计算 s 的 不同非空子序列 的个数。因为结果可能很大，所以返回答案需要对 10^9 + 7 取余 。
字符串的 子序列 是经由原字符串删除一些（也可能不删除）字符但不改变剩余字符相对位置的一个新字符串。
 例如，"ace" 是 "abcde" 的一个子序列，但 "aec" 不是。
 */
class Solution0940 {
    public static void main(String[] args) {
        String s = "abc";
        new Solution0940().distinctSubseqII(s);
    }

    private static final int MOD = 10_0000_0007;

    public int distinctSubseqII(String s) {
        int total = 0;
        int[] f = new int[26];
        int n = s.length();
        for (int i = 0; i < n; i++) {
            int c = s.charAt(i) - 'a';
            int others = (total - f[c] + MOD) % MOD;
            f[c] = 1 + total;
            total = (f[c] + others) % MOD;
        }
        return total;
    }

    public int distinctSubseqII2(String s) {
        long[] f = new long[26];
        int n = s.length();
        for (int i = 0; i < n; i++) {
            f[s.charAt(i) - 'a'] = (1 + Arrays.stream(f).sum()) % MOD;
        }
        return (int) (Arrays.stream(f).sum() % MOD);
    }

    public int distinctSubseqII1(String s) {
        int n = s.length();
        long[][] f = new long[n + 1][26];
        for (int i = 0; i < n; i++) {
            f[i + 1] = f[i].clone();
            f[i + 1][s.charAt(i) - 'a'] = (1 + Arrays.stream(f[i]).sum()) % MOD;
        }
        return (int) (Arrays.stream(f[n]).sum() % MOD);
    }
}
