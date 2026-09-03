package leetcode.problems;

/*
给你一个整数 n 和一个数字 x。
如果一个数字满足以下条件，则认为它是 有效 的：
它包含 至少一个 数字 x，并且
它 不以 数字 x 开头。
如果 n 是 有效 的，请返回 true，否则返回 false。
 */
class Solution3908 {
    public static void main(String[] args) {
        int n = 232;
        int x = 2;
        new Solution3908().validDigit(n, x);
    }

    public boolean validDigit(int n, int x) {
        boolean b = false;
        while (n > 0) {
            if (n % 10 == x) {
                b = true;
            }
            n /= 10;
        }
        return b && n != x;
    }
}
