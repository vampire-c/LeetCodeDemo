package leetcode.problems;

/*
1201. 丑数 III
丑数是可以被 a 或 b 或 c 整除的 正整数 。
给你四个整数：n 、a 、b 、c ，请你设计一个算法来找出第 n 个丑数。
 */
class Solution1201 {
    public static void main(String[] args) {
        int n = 3;
        int a = 2;
        int b = 3;
        int c = 5;
        new Solution1201().nthUglyNumber(n, a, b, c);
    }

    public int nthUglyNumber(int n, int a, int b, int c) {
        long lcmAB = lcm(a, b);
        long lcmAC = lcm(a, c);
        long lcmBC = lcm(b, c);
        long lcmABC = lcm(lcmAB, c);

        long left = 0;
        long right = Math.min((long) Math.min(Math.min(a, b), c) * n, 20_0000_0000);
        while (left + 1 < right) {
            long mid = left + (right - left) / 2;
            if (mid / a + mid / b + mid / c - mid / lcmAB - mid / lcmAC - mid / lcmBC + mid / lcmABC >= n) {
                right = mid;
            } else {
                left = mid;
            }
        }
        return (int) right;
    }

    private long lcm(long a, long b) {
        return a / gcd(a, b) * b;
    }

    private long gcd(long a, long b) {
        while (a != 0) {
            long tmp = a;
            a = b % a;
            b = tmp;
        }
        return b;
    }
}
