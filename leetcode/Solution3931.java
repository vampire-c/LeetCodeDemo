package leetcode.problems;

/*
3931. 检查相邻数字差
给你一个由数字组成的字符串 s。
如果每一对 相邻 数字之间的 绝对差 都至多为 2，则返回 true；否则返回 false。
a 和 b 之间的绝对差定义为 abs(a - b)。
 */
class Solution3931 {
    public static void main(String[] args) {
        String s = "132";
        new Solution3931().isAdjacentDiffAtMostTwo(s);
    }

    public boolean isAdjacentDiffAtMostTwo(String s) {
        char[] chars = s.toCharArray();
        for (int i = 1; i < chars.length; i++) {
            if (Math.abs(chars[i] - chars[i - 1]) > 2) {
                return false;
            }
        }
        return true;
    }
}
