package leetcode.problems;

import java.util.HashSet;
import java.util.Set;

/*
给你一个字符串 s ，请你判断字符串 s 是否存在一个长度为 2 的子字符串，在 s 反转后的字符串中也出现。
如果存在这样的子字符串，返回 true；如果不存在，返回 false 。
 */
class Solution3083 {
    public static void main(String[] args) {
        String s = "leetcode";
        new Solution3083().isSubstringPresent2(s);
    }

    public boolean isSubstringPresent(String s) {
        char[] ca = s.toCharArray();
        int[] vis = new int[26];
        for (int i = 1; i < s.length(); i++) {
            int x = ca[i - 1] - 'a';
            int y = ca[i] - 'a';
            vis[x] = 1 << y;
            if ((vis[y] >> x & 1) > 0) {
                return true;
            }
        }
        return false;
    }

    public boolean isSubstringPresent2(String s) {
        char[] ca = s.toCharArray();
        boolean[][] vis = new boolean[26][26];
        for (int i = 1; i < s.length(); i++) {
            int x = ca[i - 1] - 'a';
            int y = ca[i] - 'a';
            vis[x][y] = true;
            if (vis[y][x]) {
                return true;
            }
        }
        return false;
    }

    public boolean isSubstringPresent1(String s) {
        int l = s.length();
        Set<String> set = new HashSet<>();
        for (int i = 0; i < l - 1; i++) {
            String substring = s.substring(i, i + 2);
            set.add(substring);
        }
        StringBuilder sb = new StringBuilder(s);
        s = sb.reverse().toString();
        for (int i = 0; i < l - 1; i++) {
            String substring = s.substring(i, i + 2);
            if (set.contains(substring)) {
                return true;
            }
        }
        return false;
    }
}
