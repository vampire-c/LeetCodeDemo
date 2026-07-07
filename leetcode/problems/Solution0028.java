package leetcode.problems;

/*
给你两个字符串 haystack 和 needle ，请你在 haystack 字符串中找出 needle 字符串的第一个匹配项的下标（下标从 0 开始）。如果 needle 不是 haystack 的一部分，则返回  -1 。
 */
class Solution0028 {

    public static void main(String[] args) {
        new Solution0028().strStr("mississippi", "issip");
        // new Solution0028().strStr("a", "a");
    }

    public int strStr(String haystack, String needle) {
        int hl = haystack.length(), nl = needle.length();
        char[] hs = haystack.toCharArray(), ns = needle.toCharArray();
        for (int i = 0; i < hl - nl; i++) {
            int h = i, n = 0;
            while (n < nl && hs[h] == ns[n]) {
                h++;
                n++;
            }
            if (n == nl) {
                return i;
            }
        }
        return -1;
    }

    public int strStr1(String haystack, String needle) {
        int hl = haystack.length();
        int nl = needle.length();
        if (hl >= nl) {
            for (int i = 0; i <= hl - nl; i++) {
                boolean b = false;
                if (haystack.charAt(i) == needle.charAt(0)) {
                    for (int j = 0; j < nl; j++) {
                        if (haystack.charAt(i + j) != needle.charAt(j)) {
                            b = true;
                            break;
                        }
                    }
                    if (!b) {
                        return i;
                    }
                }
            }
        }
        return -1;
    }
}