package leetcode.problems;

import java.util.HashSet;
import java.util.Set;

/*
给你一个由英文字母组成的字符串 s ，请你找出并返回 s 中的 最好 英文字母。返回的字母必须为大写形式。
如果不存在满足条件的字母，则返回一个空字符串。
最好 英文字母的大写和小写形式必须 都 在 s 中出现。
英文字母 b 比另一个英文字母 a 更好 的前提是：英文字母表中，b 在 a 之 后 出现。
 */
class Solution2309 {
    public static void main(String[] args) {
        String s = "lEeTcOdE";
        new Solution2309().greatestLetter(s);
    }


    public String greatestLetter(String s) {
        int lower = 0;
        int upper = 0;
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isLowerCase(c)) {
                lower |= 1 << (c - 'a');
            } else {
                upper |= 1 << (c - 'A');
            }
        }
        for (int i = 25; i >= 0; i--) {
            if ((lower & upper & (1 << i)) != 0) {
                return String.valueOf((char) ('A' + i));
            }
        }
        return "";
    }

    public String greatestLetter2(String s) {
        Set<Character> set = new HashSet<>();
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            set.add(c);
        }
        for (int i = 25; i >= 0; i--) {
            if (set.contains((char) ('a' + i)) && set.contains((char) ('A' + i))) {
                return String.valueOf((char) ('A' + i));
            }
        }
        return "";
    }

    public String greatestLetter1(String s) {
        int x = 'a' - 'A';
        int[] ints = new int['z' + 1];
        char[] ca = s.toCharArray();
        for (char c : ca) {
            ints[c]++;
        }
        for (int i = 'Z'; i >= 'A'; i--) {
            if (ints[i] > 0 && ints[i + x] > 0) {
                return String.valueOf((char) i);
            }
        }
        return "";
    }
}
