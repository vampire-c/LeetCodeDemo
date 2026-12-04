package leetcode.problems;

/*
4126. 统计有效的 K 距离字符串数目
给你两个整数 n 和 k。
对于一个由小写英文字母组成、长度为 n 的字符串 s，如果对于每个满足 0 <= i < n - k 的下标 i，
s[i] 和 s[i + k] 都 不同，则称 s 是 有效 字符串。
返回长度为 n 的有效字符串的 数量 对 109 + 7 取模 的结果。
 */
class Solution4126 {
    public static void main(String[] args) {
        int n = 3;
        int k = 1;
        new Solution4126().countValidStrings(n, k);
    }

    private final int MOD = 10_0000_0007;

    public int countValidStrings(int n, int k) {
        return (int) (pow(26, k) * pow(25, n - k) % MOD);
    }

    private long pow(long x, int n) {
        long res = 1;
        for (; n > 0; n /= 2) {
            if (n % 2 > 0) {
                res = res * x % MOD;
            }
            x = x * x % MOD;
        }
        return res;
    }
}
