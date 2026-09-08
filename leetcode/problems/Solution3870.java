package leetcode.problems;

/*
给你一个整数 n。
返回将所有从 [1, n]（包含两端）范围内的整数以 标准 数字格式书写时所用到的 逗号总数。
在 标准 格式中：
从右边开始，每 三位 数字后插入一个逗号。
位数 少于四位 的数字不包含逗号。
 */
class Solution3870 {
    public static void main(String[] args) {
        int n = 1000;
        new Solution3870().countCommas(n);
    }

    public long countCommas(long n) {
        long ans = 0;
        // 从低到高，枚举逗号的位置
        for (long i = 1000; i <= n; i *= 1000) {
            // [low, n] 中的每个数都在这个位置上有一个逗号
            ans += n - i + 1;
        }
        return ans;
    }

    public int countCommas1(int n) {
        int ans = 0;
        // 从低到高，枚举逗号的位置
        for (int i = 1000; i <= n; i *= 1000) {
            // [low, n] 中的每个数都在这个位置上有一个逗号
            ans += n - i + 1;
        }
        return ans;
    }

}
