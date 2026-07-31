package leetcode.problems;

import java.util.function.Predicate;

/*
给你一个由小写英文字母和特殊字符组成的字符串 s。
你的任务是 按顺序 执行以下操作：
反转小写字母，并将它们放回原来字母所占据的位置。
反转特殊字符，并将它们放回原来特殊字符所占据的位置。
返回执行反转操作后的结果字符串。
 */
class Solution3823 {
    public static void main(String[] args) {
        String s = ")ebc#da@f(";
        new Solution3823().reverseByType(s);
    }

    public String reverseByType(String s) {
        byte[] t = s.getBytes();
        reverse(t, ch -> 'a' <= ch && ch <= 'z');
        reverse(t, ch -> !('a' <= ch && ch <= 'z'));
        return new String(t);
    }

    private void reverse(byte[] t, Predicate<Byte> f) {
        int l = 0;
        int r = t.length - 1;
        while (l < r) {
            while (l < r && f.test(t[l])) {
                l++;
            }
            while (l < r && f.test(t[r])) {
                r--;
            }
            byte tmp = t[l];
            t[l] = t[r];
            t[r] = tmp;
            l++;
            r--;
        }
    }

}
