package leetcode.problems;

/*
给你一个字符串 s，计算其 反转度。
反转度的计算方法如下：
对于每个字符，将其在 反转 字母表中的位置（'a' = 26, 'b' = 25, ..., 'z' = 1）与其在字符串中的位置（下标从1 开始）相乘。
将这些乘积加起来，得到字符串中所有字符的和。
返回 反转度。
 */
class Solution3498 {
    public static void main(String[] args) {
        String s = "abc";
        new Solution3498().reverseDegree(s);
    }

    public int reverseDegree(String s) {
        int ans = 0;
        int y = 'z' + 1;
        int i = 1;
        for (char c : s.toCharArray()) {
            ans += (y - c) * i++;
        }
        return ans;
    }
}
