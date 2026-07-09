package leetcode.problems;

/*
给你一个下标从 0 开始的字符串数组 words 和两个整数：left 和 right 。

如果字符串以元音字母开头并以元音字母结尾，那么该字符串就是一个 元音字符串 ，其中元音字母是 'a'、'e'、'i'、'o'、'u' 。

返回 words[i] 是元音字符串的数目，其中 i 在闭区间 [left, right] 内。
 */
class Solution2586 {
    public static void main(String[] args) {
        new Solution2586().vowelStrings(new String[]{"are", "amy", "u"}, 0, 2);
    }

    public int vowelStrings(String[] words, int left, int right) {
        String aeiou = "aeiou";

        int ans = 0;
        for (int i = left; i <= right; i++) {
            String word = words[i];
            if (aeiou.indexOf(word.charAt(0)) != -1 &&
                    aeiou.indexOf(word.charAt(word.length() - 1)) != -1) {
                ans++;
            }
        }
        return ans;
    }

}
