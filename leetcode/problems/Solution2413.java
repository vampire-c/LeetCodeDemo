package leetcode.problems;

/*
2413. 最小偶倍数
给你一个正整数 n ，返回 2 和 n 的最小公倍数（正整数）。
 */
class Solution2413 {
    public static void main(String[] args) {
        int n = 5;
        new Solution2413().smallestEvenMultiple(n);
    }

    public int smallestEvenMultiple2(int n) {
        return n << (n & 1);
        // n 为奇数2进制最后一位为1,n&1=1,n左移1位(相当于乘以2) n<<1
        // n 为偶数2进制最后一位为0,n&1=0,n左移0位(不变) n<<0
    }

    public int smallestEvenMultiple1(int n) {
        return (n % 2 + 1) * n;
        // n 为奇数 (1+1)*n
        // n 为偶数 (0+1)*n
    }

    public int smallestEvenMultiple(int n) {
        if (n % 2 == 0) {
            return n;
        } else {
            return n * 2;
        }
    }
}
