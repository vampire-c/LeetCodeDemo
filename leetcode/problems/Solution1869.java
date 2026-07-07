package leetcode.problems;

/*
给你一个二进制字符串 s 。如果字符串中由 1 组成的 最长 连续子字符串 严格长于 由 0 组成的 最长 连续子字符串，返回 true ；否则，返回 false 。

例如，s = "110100010" 中，由 1 组成的最长连续子字符串的长度是 2 ，由 0 组成的最长连续子字符串的长度是 3 。
注意，如果字符串中不存在 0 ，此时认为由 0 组成的最长连续子字符串的长度是 0 。字符串中不存在 1 的情况也适用此规则。
 */
class Solution1869 {

    static void main(String[] args) {
        new Solution1869().checkZeroOnes("1101");
    }

    public boolean checkZeroOnes(String s) {
        int zero = 0, one = 0;
        for (int i = 0, n = s.length(); i < n; ) {
            int st = i;
            char v = s.charAt(i);
            for (; i < n && s.charAt(i) == v; i++) {
            }
            if (v == '1') {
                one = Math.max(one, i - st);
            } else {
                zero = Math.max(zero, i - st);
            }
        }
        return one > zero;
    }

    public boolean checkZeroOnes1(String s) {
        char[] ca = s.toCharArray();
        int zero = 0, one = 0;
        char pre = '#';
        int cnt = 0;
        for (char c : ca) {
            if (c == pre) {
                cnt++;
            } else {
                if (pre == '0') {
                    zero = Math.max(zero, cnt);
                } else if (pre == '1') {
                    one = Math.max(one, cnt);
                }
                cnt = 1;
            }
            pre = c;
        }
        if (pre == '0') {
            zero = Math.max(zero, cnt);
        } else if (pre == '1') {
            one = Math.max(one, cnt);
        }
        return one > zero;
    }

}