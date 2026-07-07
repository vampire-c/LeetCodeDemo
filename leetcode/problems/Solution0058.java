package leetcode.problems;

/*
给你一个字符串 s，由若干单词组成，单词前后用一些空格字符隔开。返回字符串中 最后一个 单词的长度。

单词 是指仅由字母组成、不包含任何空格字符的最大子字符串。
 */
class Solution0058 {

    public static void main(String[] args) {
        new Solution0058().lengthOfLastWord("HelloWorld");
    }

    public int lengthOfLastWord(String s) {
        char[] ca = s.toCharArray();
        int i = ca.length - 1;
        while (ca[i] == ' ') {
            i--;
        }
        int j = i - 1;
        while (j >= 0 && ca[j] != ' ') {
            j--;
        }
        return i - j;
    }

    public int lengthOfLastWord1(String s) {
        String[] split = s.split(" ");
        return split[split.length - 1].length();
    }
}