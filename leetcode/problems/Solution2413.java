package leetcode.problems;

/*
给你一个正整数 n ，返回 2 和 n 的最小公倍数（正整数）。
 */
class Solution2413 {
    public static void main(String[] args) {
        new Solution2413().smallestEvenMultiple(5);
    }

    public int smallestEvenMultiple2(int n) {
        return n << (n & 1);
    }

    public int smallestEvenMultiple1(int n) {
        return (n % 2 + 1) * n;
    }

    public int smallestEvenMultiple(int n) {
        return n % 2 == 0 ? n : n * 2;
    }
}
