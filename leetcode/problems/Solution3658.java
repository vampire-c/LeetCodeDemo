package leetcode.problems;


class Solution3658 {
    public static void main(String[] args) {
        new Solution3658().gcdOfOddEvenSums(5);
    }

    public int gcdOfOddEvenSums(int n) {
        return n;
    }

    public int gcdOfOddEvenSums1(int n) {
        int sumOdd = sumOdd(n);
        int sumEven = sumEven(n);
        int gcd = gcd(sumOdd, sumEven);
        return gcd;
    }

    private int gcd(int sumOdd, int sumEven) {
        if (sumEven == 0) {
            return sumOdd;
        } else {
            return gcd(sumEven, sumOdd % sumEven);
        }
    }

    private int sumOdd(int n) {
        int sum = (1 + 2 * n - 1) * n / 2;
        sum = (n + 2 * n * n - n) / 2;
        sum = n * n;
        return sum;
    }

    private int sumEven(int n) {
        int sum = (2 + 2 * n) * n / 2;
        sum = (2 * n + 2 * n * n) / 2;
        sum = n + n * n;
        return sum;
    }

}
