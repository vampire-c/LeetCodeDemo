package leetcode.problems;

/*
748. 最短补全词
给你一个字符串 licensePlate 和一个字符串数组 words ，请你找出 words 中的 最短补全词 。
补全词 是一个包含 licensePlate 中所有字母的单词。忽略 licensePlate 中的 数字和空格 。
不区分大小写。如果某个字母在 licensePlate 中出现不止一次，那么该字母在补全词中的出现次数应当一致或者更多。
例如：licensePlate = "aBc 12c"，那么它的补全词应当包含字母 'a'、'b' （忽略大写）和两个 'c' 。
可能的 补全词 有 "abccdef"、"caaacab" 以及 "cbca" 。
请返回 words 中的 最短补全词 。题目数据保证一定存在一个最短补全词。
当有多个单词都符合最短补全词的匹配条件时取 words 中 第一个 出现的那个。
 */
class Solution0748 {
    public static void main(String[] args) {
        String licensePlate = "1s3 PSt";
        String[] words = new String[]{"step", "steps", "stripe", "stepple"};
        new Solution0748().shortestCompletingWord(licensePlate, words);
    }

    public String shortestCompletingWord(String licensePlate, String[] words) {
        int[] cnt = getCnt(licensePlate);
        String ans = null;
        for (String s : words) {
            int[] cur = getCnt(s);
            boolean flag = true;
            for (int i = 0; i < 26 && flag; i++) {
                if (cnt[i] > cur[i]) {
                    flag = false;
                }
            }
            if (flag && (ans == null || ans.length() > s.length())) {
                ans = s;
            }
        }
        return ans;
    }

    private int[] getCnt(String s) {
        int[] cnt = new int[26];
        for (char c : s.toCharArray()) {
            if (Character.isLetter(c)) {
                cnt[Character.toLowerCase(c) - 'a']++;
            }
        }
        return cnt;
    }


}
