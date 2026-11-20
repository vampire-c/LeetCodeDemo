package leetcode.problems;

/*
326. 3 的幂
给定一个整数，写一个函数来判断它是否是 3 的幂次方。如果是，返回 true ；否则，返回 false 。
整数 n 是 3 的幂次方需满足：存在整数 x 使得 n == 3^x
 */
class Solution0326 {

    static void main(String[] args) {
        int n = 27;
        new Solution0326().isPowerOfThree(n);
    }

    public boolean isPowerOfThree(int n) {
        return n > 0 && 1162261467 % n == 0;
    }

    int x;
    int max;

    {
        x = 1;
        max = (int) (Math.pow(2, 31) - 1);
        while (x * 3 > 0 && x < max) {
            x *= 3;
        }
    }

    public boolean isPowerOfThree1(int n) {
        return n > 0 && x % n == 0;
    }
}