package leetcode.problems;

/*
693. 交替位二进制数
给定一个正整数，检查它的二进制表示是否总是 0、1 交替出现：换句话说，就是二进制表示中相邻两位的数字永不相同。

101         n
010         tmp
001

 */
class Solution0693 {
    public static void main(String[] args) {
        int n = 10;
        new Solution0693().hasAlternatingBits(n);
    }

    public boolean hasAlternatingBits(int n) {
        int x = (n >> 1) ^ n;
        return ((x + 1) & x) == 0;
    }

    public boolean hasAlternatingBits1(int n) {
        String s = Integer.toBinaryString(n);
        if (s.charAt(s.length() - 1) == '0') {
            s += "10";
        } else {
            s += "01";
        }
        return s.substring(2).equals(Integer.toBinaryString(n));
    }

}
