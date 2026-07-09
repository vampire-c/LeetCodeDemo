package leetcode.problems;

/*
给你一个整数 n。

将 n 中所有的 非零数字 按照它们的原始顺序连接起来，形成一个新的整数 x。如果不存在 非零数字 ，则 x = 0。

sum 为 x 中所有数字的 数字和 。

返回一个整数，表示 x * sum 的值。
 */
class Solution3754 {
    public static void main(String[] args) {
        new Solution3754().sumAndMultiply(10203004);
    }

    public long sumAndMultiply(int n) {
        long x = 0;
        long sum = 0;
        long pow10 = 1;
        while (n > 0) {
            int temp = n % 10;
            if (temp > 0) {
                x += temp * pow10;
                sum += temp;
                pow10 *= 10;
            }
            n /= 10;
        }
        return x * sum;
    }
}
