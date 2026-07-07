package leetcode.problems;

/*
给你一个非负整数 x ，计算并返回 x 的 算术平方根 。
由于返回类型是整数，结果只保留 整数部分 ，小数部分将被 舍去 。
注意：不允许使用任何内置指数函数和算符，例如 pow(x, 0.5) 或者 x ** 0.5 。
 */
class Solution0069 {

    public static void main(String[] args) {
        new Solution0069().mySqrt(8);
    }

    public int mySqrt(int x) {
        int intMax = (int) Math.sqrt(Integer.MAX_VALUE);
        int left = 0;
        int right = Math.min(x, intMax) + 1;
        while (left + 1 < right) {
            int m = (left + right) >>> 1;
            if (m * m <= x) {
                left = m;
            } else {
                right = m;
            }
        }
        return left;
    }
}