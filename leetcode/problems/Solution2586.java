package leetcode.problems;

/*
2586. 统计范围内的元音字符串数
给你一个下标从 0 开始的字符串数组 words 和两个整数：left 和 right 。
如果字符串以元音字母开头并以元音字母结尾，那么该字符串就是一个 元音字符串 ，其中元音字母是 'a'、'e'、'i'、'o'、'u' 。
返回 words[i] 是元音字符串的数目，其中 i 在闭区间 [left, right] 内。
 */
class Solution2586 {
    public static void main(String[] args) {
        String[] words = new String[]{"are", "amy", "u"};
        int left = 0;
        int right = 2;
        new Solution2586().vowelStrings(words, left, right);
    }

    public int vowelStrings(String[] words, int left, int right) {
        String aeiou = "aeiou";
        int ans = 0;
        for (int i = left; i <= right; i++) {
            String word = words[i];
            char c0 = word.charAt(0);
            char c_1 = word.charAt(word.length() - 1);
            if (aeiou.indexOf(c0) != -1
                    && aeiou.indexOf(c_1) != -1) {
                ans++;
            }
        }
        return ans;
    }

}
