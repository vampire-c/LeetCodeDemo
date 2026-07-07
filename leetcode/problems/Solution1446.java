package leetcode.problems;

/*
给你一个字符串 s ，字符串的「能量」定义为：只包含一种字符的最长非空子字符串的长度。

请你返回字符串 s 的 能量。
 */
class Solution1446 {

    static void main(String[] args) {
        // new Solution1446().maxPower("abbcccddddeeeeedcba");
        new Solution1446().maxPower("leetcode");
    }

    public int maxPower(String s) {
        char[] ca = s.toCharArray();
        int ans = 1;
        int count = 1;
        for (int i = 1; i < ca.length; i++) {
            if (ca[i] == ca[i - 1]) {
                count++;
                ans = Math.max(ans, count);
            } else {
                count = 1;
            }
        }
        return ans;
    }
}