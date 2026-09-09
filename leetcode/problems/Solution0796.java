package leetcode.problems;

import java.util.ArrayList;
import java.util.List;

/*
给定两个字符串, s 和 goal。如果在若干次旋转操作之后，s 能变成 goal ，那么返回 true 。
s 的 旋转操作 就是将 s 最左边的字符移动到最右边。
例如, 若 s = 'abcde'，在旋转一次之后结果就是'bcdea' 。
 */
class Solution0796 {
    public static void main(String[] args) {
        String s = "abcde";
        String goal = "cdeab";
        new Solution0796().rotateString(s, goal);
    }

    public boolean rotateString(String s, String goal) {
        return s.length() == goal.length() &&
                !kmpSearch((s + s).toCharArray(), goal.toCharArray()).isEmpty();
    }

    private List<Integer> kmpSearch(char[] text, char[] pattern) {
        int m = pattern.length;
        int[] pi = new int[m];
        int cnt = 0;
        for (int i = 1; i < m; i++) {
            char b = pattern[i];
            while (cnt > 0 && pattern[cnt] != b) {
                cnt = pi[cnt - 1];
            }
            if (pattern[cnt] == b) {
                cnt++;
            }
            pi[i] = cnt;
        }
        List<Integer> pos = new ArrayList<>();
        cnt = 0;
        for (int i = 0; i < text.length; i++) {
            char b = text[i];
            while (cnt > 0 && pattern[cnt] != b) {
                cnt = pi[cnt - 1];
            }
            if (pattern[cnt] == b) {
                cnt++;
            }
            if (cnt == m) {
                pos.add(i - m + 1);
                cnt = pi[cnt - 1];
            }
        }
        return pos;
    }

    public boolean rotateString2(String s, String goal) {
        return s.length() == goal.length() && (s + s).contains(goal);
    }

    public boolean rotateString1(String s, String goal) {
        int length = s.length();
        for (int i = 0; i < length; i++) {
            if (goal.equals(s)) {
                return true;
            } else {
                s = s.substring(1) + s.charAt(0);
            }
        }
        return false;
    }
}
