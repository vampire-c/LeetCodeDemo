package leetcode.problems;

import java.util.Arrays;

/*
给定字符串 s 和 t ，判断 s 是否为 t 的子序列。
字符串的一个子序列是原始字符串删除一些（也可以不删除）字符而不改变剩余字符相对位置形成的新字符串。
（例如，"ace"是"abcde"的一个子序列，而"aec"不是）。
进阶：
如果有大量输入的 S，称作 S1, S2, ... , Sk 其中 k >= 10亿，你需要依次检查它们是否为 T 的子序列。
在这种情况下，你会怎样改变代码？
 */
class Solution0392 {

    static void main(String[] args) {
        new Solution0392().isSubsequence("abc", "ahbgdc");
        // new Solution0392().isSubsequence("axc", "ahbgdc");
    }

    public boolean isSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();
        int[][] f = new int[m + 1][26];
        for (int i = 0; i < 26; i++) {
            f[m][i] = m;
        }

        for (int i = m - 1; i > 0; i--) {
            for (int j = 0; j < 26; j++) {
                if (t.charAt(i) == j + 'a') {
                    f[i][j] = i;
                } else {
                    f[i][j] = f[i + 1][j];
                }
            }
        }

        int add = 0;
        for (int i = 0; i < n; i++) {
            if (f[add][s.charAt(i) - 'a'] == m) {
                return false;
            }
            add = f[add][s.charAt(i) - 'a'] + 1;
        }
        return true;
    }

    public boolean isSubsequence3(String s, String t) {
        int n = t.length();
        int[][] nxt = new int[n + 1][26];
        Arrays.fill(nxt[n], n);
        for (int i = n - 1; i >= 0; i--) {
            nxt[i] = nxt[i + 1].clone();
            nxt[i][t.charAt(i) - 'a'] = i;
        }
        // 这个写法无论 s 为空还是 t 为空，都能算出正确答案
        int i = -1;
        for (char c : s.toCharArray()) {
            i = nxt[i + 1][c - 'a'];
            if (i == n) { // c 不在 t 中,说明 s 不是 t 的子序列
                return false;
            }
        }
        return true; // s 是 t 的子序列
    }

    public boolean isSubsequence1(String s, String t) {
        if (s.isEmpty()) {
            return true;
                   }
        char[] sChars = s.toCharArray();
        char[] tChars = t.toCharArray();
        for (int i = 0, j = 0; i < sChars.length && j < tChars.length; j++) {
            if (sChars[i] == tChars[j]) {
                if (i == sChars.length - 1) {
                    return true;
                }
                i++;
            }
        }
        return false;
    }
}
