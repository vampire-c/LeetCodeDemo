package leetcode.problems;

/*
给你两个整数 n 和 t 。请你返回大于等于 n 的 最小 整数，且该整数的 各数位之积 能被 t 整除。
 */
class Solution3345 {
    public static void main(String[] args) {
        new Solution3345().smallestNumber(15, 3);
    }


    public int smallestNumber(int n, int t) {
        for (int i = n; ; i++) {
            int s = 1;
            for (int j = i; j > 0; j /= 10) {
                s *= (j % 10);

            }
            if (s % t == 0) {
                return i;
            }
        }
    }
}
