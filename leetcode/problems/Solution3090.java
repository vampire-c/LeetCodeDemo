package leetcode.problems;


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
