package leetcode.problems;

/*
给你一个字符串 s 和一个整数 k。
反转 s 的前 k 个字符，并返回结果字符串。
 */
class Solution3794 {
    public static void main(String[] args) {
        new Solution3794().reversePrefix("abcdefg", 4);
    }

    public String reversePrefix(String s, int k) {
        StringBuilder ans = new StringBuilder(s.substring(0, k)).reverse();
        ans.append(s.substring(k));
        return ans.toString();
    }

    public String reversePrefix1(String s, int k) {
        if (k <= 1) {
            return s;
        }
        char[] ca = s.toCharArray();
        for (int left = 0, right = k - 1; left < right; left++, right--) {
            char c = ca[left];
            ca[left] = ca[right];
            ca[right] = c;
        }
        return new String(ca);
    }
}
