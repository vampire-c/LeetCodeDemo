package leetcode.problems;

/*
给你一个字符串 s ，请找出满足每个字符最多出现两次的最长子字符串，并返回该子字符串的 最大 长度。
 */
class Solution3090 {
    public static void main(String[] args) {
        String s = "bcbbbcba";
        new Solution3090().maximumLengthSubstring(s);
    }

    public int maximumLengthSubstring(String s) {
        char[] ca = s.toCharArray();
        int ans = 0;
        int left = 0;
        int[] cnt = new int[26];
        for (int i = 0; i < s.length(); i++) {
            int b = ca[i] - 'a';
            cnt[b]++;
            while (cnt[b] > 2) {
                cnt[ca[left] - 'a']--;
                left++;
            }
            ans = Math.max(ans, i - left + 1);
        }
        return ans;
    }
}
