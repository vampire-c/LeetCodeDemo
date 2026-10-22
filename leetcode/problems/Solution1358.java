package leetcode.problems;

/*
1358. 包含所有三种字符的子字符串数目
给你一个字符串 s ，它只包含三种字符 a, b 和 c 。
请你返回 a，b 和 c 都 至少 出现过一次的子字符串数目。
 */
class Solution1358 {
    public static void main(String[] args) {
        String s = "abcabc";
        new Solution1358().numberOfSubstrings(s);
    }

    public int numberOfSubstrings(String s) {
        char[] chars = s.toCharArray();
        int[] cnt = new int[3];
        int ans = 0;
        int left = 0;
        for (char ch : chars) {
            cnt[ch - 'a']++;
            while (cnt[0] > 0 && cnt[1] > 0 && cnt[2] > 0) {
                cnt[chars[left] - 'a']--;
                left++;
            }
            ans += left;
        }
        return ans;
    }
}
