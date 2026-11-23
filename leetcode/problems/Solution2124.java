package leetcode.problems;

import java.util.Arrays;

/*
2124. 检查是否所有 A 都在 B 之前
给你一个 仅 由字符 'a' 和 'b' 组成的字符串  s 。
如果字符串中 每个 'a' 都出现在 每个 'b' 之前，返回 true ；否则，返回 false 。
 */
class Solution2124 {
    public static void main(String[] args) {
        String s = "aaabba";
        new Solution2124().checkString(s);
    }

    public boolean checkString(String s) {
        return !s.contains("ba");
    }

    public boolean checkString1(String s) {
        char[] chars = s.toCharArray();
        Arrays.sort(chars);
        return s.equals(new String(chars));
    }
}
