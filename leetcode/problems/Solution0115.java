package leetcode.problems;

/*
115. 不同的子序列
给你两个字符串 s 和 t ，统计并返回在 s 的 子序列 中 t 出现的个数。
测试用例保证结果在 32 位有符号整数范围内。
 */
class Solution0115 {
    public static void main(String[] args) {
        String s = "tabbbit";
        String t = "tabbit";
        new Solution0115().numDistinct(s, t);
    }

    public int numDistinct(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n < m) {
            return 0;
        }

        char[] chars = s.toCharArray();
        char[] chart = t.toCharArray();
        int[] f = new int[m + 1];
        f[0] = 1;
        for (int i = 0; i < n; i++) {
            for (int j = Math.min(i, m - 1); j >= Math.max(m - n + i, 0); j--) {
                if (chars[i] == chart[j]) {
                    f[j + 1] += f[j];
                }
            }
        }
        return f[m];
    }

    public int numDistinct2(String s, String t) {
        int n = s.length();
        int m = t.length();
        if (n < m) {
            return 0;
        }
        char[] chars = s.toCharArray();
        char[] chart = t.toCharArray();
        int[][] f = new int[n + 1][m + 1];
        f[0][0] = 1;
        for (int i = 0; i < n; i++) {
            f[i + 1][0] = 1;
            for (int j = Math.max(m - n + i, 0); j < Math.min(i + 1, m); j++) {
                f[i + 1][j + 1] = f[i][j + 1];
                if (chars[i] == chart[j]) {
                    f[i + 1][j + 1] += f[i][j];
                }
            }
        }
        return f[n][m];
    }

    public int numDistinct1(String s, String t) {
        int n = s.length();
        int m = t.length();
        int[][] memo = new int[n][m];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                memo[i][j] = -1;
            }
        }
        return dfs(n - 1, m - 1, s.toCharArray(), t.toCharArray(), memo);
    }

    private int dfs(int i, int j, char[] s, char[] t, int[][] memo) {
        if (i < j) {
            return 0;
        }
        if (j < 0) {
            return 1;
        }
        if (memo[i][j] != -1) {
            return memo[i][j];
        }
        int res = dfs(i - 1, j, s, t, memo);
        if (s[i] == t[j]) {
            res += dfs(i - 1, j - 1, s, t, memo);
        }
        return memo[i][j] = res;
    }


}
