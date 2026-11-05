package leetcode.problems;

/*
4073. 统计好字符串数目
给你一个整数 n。
如果一个字符串仅由字符 'a' 和 'b' 组成，且满足以下条件之一，则该字符串被认为是 好的 ：
 它只包含 一种 字符，且其长度为 奇数 。
 它可以写成 s = s1 + s2 的形式，其中 s1 和 s2 是 非空的好 字符串，且 s1 的最后一个字符与 s2 的第一个字符不同。
返回长度为 n 的 好的 字符串的数量，模 109 + 7。
这里，+ 表示字符串拼接。
 */
class Solution4073 {
    public static void main(String[] args) {
        long n = 10;
        new Solution4073().countGoodStrings(n);
    }

    private final int MOD = 10_0000_0007;

    public int countGoodStrings(long n) {
        long[][] m = {{1, 1}, {1, 0}};
        long[][] f1 = {{2}, {0}}; // 这里初始化成 2,就不用把答案乘以 2 了
        long[][] fn = powMul(m, n - 1, f1);
        return (int) fn[0][0];
    }

    private long[][] powMul(long[][] a, long n, long[][] f) {
        long[][] res = f;
        while (n > 0) {
            if ((n & 1) > 0) {
                res = mul(a, res);
            }
            a = mul(a, a);
            n >>= 1;
        }
        return res;
    }

    private long[][] mul(long[][] a, long[][] b) {
        long[][] c = new long[a.length][b[0].length];
        for (int i = 0; i < a.length; i++) {
            for (int j = 0; j < a[i].length; j++) {
                if (a[i][j] == 0) {
                    continue;
                }
                for (int k = 0; k < b[j].length; k++) {
                    c[i][k] = (c[i][k] + a[i][j] * b[j][k]) % MOD;
                }
            }
        }
        return c;
    }
}
