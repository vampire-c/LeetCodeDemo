package leetcode.problems;

/*
假设你正在爬楼梯。需要 n 阶你才能到达楼顶。
每次你可以爬 1 或 2 个台阶。你有多少种不同的方法可以爬到楼顶呢？
 */
class Solution0070 {

    public static void main(String[] args) {
        int n = 3;
        new Solution0070().climbStairs(n);
    }

    public int climbStairs(int n) {
        int[][] m = new int[][]{
                {1, 1},
                {1, 0}
        };
        int[][] f0 = new int[][]{{1}, {0}};
        int[][] fn = powMul(m, n, f0);
        return fn[0][0];
    }

    // a^n * f0
    private int[][] powMul(int[][] a, int n, int[][] f0) {
        int[][] res = f0;
        while (n > 0) {
            if ((n & 1) > 0) {
                res = mul(a, res);
            }
            a = mul(a, a);
            n >>= 1;
        }
        return res;
    }

    // 返回矩阵 a 和矩阵 b 相乘的结果
    private int[][] mul(int[][] a, int[][] b) {
        int[][] c = new int[a.length][b[0].length];
        for (int i = 0; i < a.length; i++) {
            for (int k = 0; k < a[i].length; k++) {
                if (a[i][k] == 0) {
                    continue;
                }
                for (int j = 0; j < b[k].length; j++) {
                    c[i][j] += a[i][k] * b[k][j];
                }
            }
        }
        return c;
    }


    public int climbStairs4(int n) {
        int f0 = 1;
        int f1 = 1;
        for (int i = 2; i <= n; i++) {
            int newF = f0 + f1;
            f0 = f1;
            f1 = newF;
        }
        return f1;
    }

    public int climbStairs3(int n) {
        int[] f = new int[n + 1];
        f[0] = f[1] = 1;
        for (int i = 2; i <= n; i++) {
            int i1 = f[i - 1];
            int i2 = f[i - 2];
            f[i] = i1 + i2;
        }
        return f[n];
    }

    public int climbStairs2(int n) {
        int[] memo = new int[n + 1];
        return dfs2(n, memo);
    }

    private int dfs2(int i, int[] memo) {
        if (i <= 1) {
            return 1;
        }
        if (memo[i] != 0) {
            return memo[i];
        }
        int i1 = dfs2(i - 1, memo);
        int i2 = dfs2(i - 2, memo);
        return memo[i] = i1 + i2;
    }


    // 超时
    public int climbStairs1(int n) {
        return dfs1(n);
    }

    private int dfs1(int i) {
        if (i <= 1) { // 递归边界
            return 1;
        }
        int i1 = dfs1(i - 1);
        int i2 = dfs1(i - 2);
        return i1 + i2;
    }
}