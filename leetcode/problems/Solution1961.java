package leetcode.problems;

/*
1961. 检查字符串是否为数组前缀
给你一个字符串 s 和一个字符串数组 words ，请你判断 s 是否为 words 的 前缀字符串 。
字符串 s 要成为 words 的 前缀字符串 ，需要满足：s 可以由 words 中的前 k（k 为 正数 ）个字符串按顺序相连得到，且 k 不超过 words.length 。
如果 s 是 words 的 前缀字符串 ，返回 true ；否则，返回 false 。
 */
class Solution1961 {
    public static void main(String[] args) {
        String s = "iloveleetcode";
        String[] words = new String[]{"i", "love", "leetcode", "apples"};
        new Solution1961().isPrefixString(s, words);
    }

    public boolean isPrefixString(String s, String[] words) {
        int n = s.length();
        int l = 0;
        int r = 0;
        for (String word : words) {
            r += word.length();
            if (r > n || !word.equals(s.substring(l, r))) {
                return false;
            }
            if (r == n) {
                return true;
            }
            l = r;
        }
        return false;
    }

    public boolean isPrefixString1(String s, String[] words) {
        int l = s.length();
        StringBuilder sb = new StringBuilder();
        for (String word : words) {
            sb.append(word);
            if (sb.length() > l) {
                return false;
            }
            if (s.equals(sb.toString())) {
                return true;
            }
        }
        return false;
    }
}
