package leetcode.problems;

/*
4092. 二进制位得分
给你两个整数 a 和 b。
设 s1 和 s2 分别为 a 和 b 的二进制表示中置位的数量。
这两个整数的得分定义如下：
  如果 s1 >= s2，则得分为 s1 * s2。
  否则，得分为 s2 / s1，其中除法采用整数除法。
返回一个整数，表示 a 和 b 的得分。
置位是指数的二进制表示中值为 1 的位。
 */
class Solution4092 {
    public static void main(String[] args) {
        int a = 14;
        int b = 6;
        new Solution4092().calculateScore(a, b);
    }

    public int calculateScore(int a, int b) {
        int s1 = Integer.bitCount(a);
        int s2 = Integer.bitCount(b);
        return s1 >= s2 ? s1 * s2 : s2 / s1;
    }

    public int calculateScore1(int a, int b) {
        String s1 = Integer.toBinaryString(a);
        String s2 = Integer.toBinaryString(b);
        int i1 = 0;
        for (char c : s1.toCharArray()) {
            if (c == '1') {
                i1++;
            }
        }
        int i2 = 0;
        for (char c : s2.toCharArray()) {
            if (c == '1') {
                i2++;
            }
        }
        if (i1 >= i2) {
            return i1 * i2;
        } else {
            return i2 / i1;
        }
    }

}
