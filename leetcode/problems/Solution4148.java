package leetcode.problems;

/*
4148. 字符总分
给你两个字符串 word 和 chars，以及一个与 chars 长度相同的整数数组 limits。
对于每个下标 i，chars[i] 在 word 中的前 limits[i] 次 出现 各得 1 分。
此后，chars[i] 每次出现得 0 分。word 中未出现在 chars 中的字符也各得 0 分。
返回 word 的 总分，即其中所有字符的得分之和。
 */
class Solution4148 {
    public static void main(String[] args) {
        String word = "aabbc";
        String chars = "abc";
        int[] limits = new int[]{2, 1, 3};
        new Solution4148().calculateScore(word, chars, limits);
    }

    public int calculateScore(String word, String chars, int[] limits) {
        int[] cnt = new int[26];
        for (char ch : word.toCharArray()) {
            cnt[ch - 'a']++;
        }
        int ans = 0;
        for (int i = 0; i < limits.length; i++) {
            int ch = chars.charAt(i) - 'a';
            ans += Math.min(cnt[ch], limits[i]);
        }
        return ans;
    }

}
