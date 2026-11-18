package leetcode.problems;

/*
给你一个整数 n，请你帮忙计算并返回该整数「各位数字之积」与「各位数字之和」的差。
 */
class Solution1281 {
    public static void main(String[] args) {
        int n = 234;
        new Solution1281().subtractProductAndSum(n);
    }

    public int subtractProductAndSum(int n) {
        int product = 1;
        int sum = 0;
        while (n > 0) {
            int i = n % 10;
            product *= i;
            sum += i;
            n /= 10;
        }
        return product - sum;
    }
}
