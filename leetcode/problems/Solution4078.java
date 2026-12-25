package leetcode.problems;

import java.util.HashSet;
import java.util.Set;

/*
4078. 连续三项斐波那契数之和
给你一个整数 n。
斐波那契数列 以 0 和 1 开始，之后的每个数都是前两个数之和。它的前几项为 0, 1, 1, 2, 3, 5, 8, 13, ...。
如果 n 可以表示为斐波那契数列中 连续三项之和，则返回 true；否则返回 false。
 */
class Solution4078 {
    public static void main(String[] args) {
        int n = 16;
        new Solution4078().threeFibonacciSum(n);
    }

    private static final Set<Integer> fibSet = new HashSet<>();

    static {
        int a = 0;
        int b = 1;
        while (b < 1e9) {
            int x = a + b;
            a = b;
            b = x;
            fibSet.add(b);
        }
    }

    public boolean threeFibonacciSum(int n) {
        return n % 2 == 0 && fibSet.contains(n / 2);
    }
}
