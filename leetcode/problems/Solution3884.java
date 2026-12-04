package leetcode.problems;

/*
3884. 双端字符匹配
给你一个长度为 n 的字符串 s，其中只包含小写英文字母。
返回最小的下标 i，使得 s[i] == s[n - i - 1]。
如果不存在这样的下标，返回 -1。
 */
class Solution3884 {
    public static void main(String[] args) {
        String s = "abcacbd";
        new Solution3884().firstMatchingIndex(s);
    }

    public int firstMatchingIndex(String s) {
        char[] chars = s.toCharArray();
        int n = s.length();
        // for (int i = 0; i < n; i++) {
        for (int i = 0; i <= n / 2; i++) {
            if (chars[i] == chars[n - i - 1]) {
                return i;
            }
        }
        return -1;
    }
}
