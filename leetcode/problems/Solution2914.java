package leetcode.problems;

/*
2914. 使二进制字符串变美丽的最少修改次数
给你一个长度为偶数下标从 0 开始的二进制字符串 s 。
如果可以将一个字符串分割成一个或者更多满足以下条件的子字符串，那么我们称这个字符串是 美丽的 ：
  每个子字符串的长度都是 偶数 。
  每个子字符串都 只 包含 1 或 只 包含 0 。
你可以将 s 中任一字符改成 0 或者 1 。
请你返回让字符串 s 美丽的 最少 字符修改次数。
 */
class Solution2914 {
    public static void main(String[] args) {
        String s = "1001";
        new Solution2914().minChanges(s);
    }

    public int minChanges(String s) {
        int ans = 0;
        for (int i = 0; i < s.length(); i++) {
            if (s.charAt(i) != s.charAt(i + 1)) {
                ans++;
            }
        }
        return ans;
    }

    public int minChanges1(String s) {
        char[] chars = s.toCharArray();
        int ans = 0;
        for (int i = 0; i < chars.length; i += 2) {
            if (chars[i] != chars[i + 1]) {
                ans++;
            }
        }
        return ans;
    }
}
