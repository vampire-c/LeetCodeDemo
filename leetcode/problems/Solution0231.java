package leetcode.problems;

/*
231. 2 的幂
给你一个整数 n，请你判断该整数是否是 2 的幂次方。如果是，返回 true ；否则，返回 false 。
如果存在一个整数 x 使得 n == 2x ，则认为 n 是 2 的幂次方。
 */
class Solution0231 {

    static void main(String[] args) {
        int n = 10;
        new Solution0231().isPowerOfTwo(n);
    }

    public boolean isPowerOfTwo(int n) {
        return n > 0 && Integer.bitCount(n) == 1;
    }

    public boolean isPowerOfTwo2(int n) {
        // 如果 n是2的幂次方,8(1000)
        // -n 就是 0111+1 => 1000 => 1000
        // 所以 (n&-n) == n
        return n > 0 && (n & -n) == n;
    }

    public boolean isPowerOfTwo1(int n) {
        // 如果n是2的幂次方,二进制都是 1, 10, 100, 1000, 10000
        //            减一之后变成了 0, 01, 011, 0111, 01111
        // 做了 & 运算后结果为 0
        return n > 0 && (n & (n - 1)) == 0;
    }
}