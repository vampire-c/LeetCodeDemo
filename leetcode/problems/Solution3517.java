package leetcode.problems;


import java.util.Arrays;

class Solution3517 {
    public static void main(String[] args) {
        new Solution3517().smallestPalindrome("babab");
    }

    public String smallestPalindrome(String s) {
        int n = s.length();
        int m = n / 2;
        char[] t = s.substring(0, m).toCharArray();
        Arrays.sort(t);

        StringBuilder ans = new StringBuilder();
        ans.append(t);
        if (n % 2 > 0) {
            ans.append(s.charAt(m));
        }
        for (int i = m - 1; i >= 0; i--) {
            ans.append(t[i]);
        }
        return ans.toString();
    }

    public String smallestPalindrome1(String s) {
        int l = s.length();
        int partition = l / 2;

        char[] chars = s.toCharArray();
        Arrays.sort(chars, 0, partition);

        for (int i = 0; i < partition; i++) {
            chars[l - 1 - i] = chars[i];
        }
        return new String(chars);
    }
}
