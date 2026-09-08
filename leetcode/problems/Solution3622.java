package leetcode.problems;

/*
给你一个正整数 n。请判断 n 是否可以被以下两值之和 整除：
n 的 数字和（即其各个位数之和）。
n 的 数字积（即其各个位数之积）。
如果 n 能被该和整除，返回 true；否则，返回 false。
 */
class Solution3622 {
    public static void main(String[] args) {
        int n = 99;
        new Solution3622().checkDivisibility(n);
    }

    public boolean checkDivisibility(int n) {
        int x = n;
        int sum = 0;
        int product = 1;
        while (x > 0) {
            int temp = x % 10;
            sum += temp;
            product *= temp;
            x /= 10;
        }
        return n % sum == 0 && n % product == 0;
    }
}
