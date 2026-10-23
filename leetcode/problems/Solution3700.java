package leetcode.problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/*
3700. 锯齿形数组的总数 II
给你三个整数 n、l 和 r。
长度为 n 的锯齿形数组定义如下：
 每个元素的取值范围为 [l, r]。
 任意 两个 相邻的元素都不相等。
 任意 三个 连续的元素不能构成一个 严格递增 或 严格递减 的序列。
返回满足条件的锯齿形数组的总数。
由于答案可能很大，请将结果对 109 + 7 取余数。
序列 被称为 严格递增 需要满足：当且仅当每个元素都严格大于它的前一个元素（如果存在）。
序列 被称为 严格递减 需要满足，当且仅当每个元素都严格小于它的前一个元素（如果存在）。
 */
class Solution3700 {
    public static void main(String[] args) {
        int n = 3;
        int l = 4;
        int r = 5;
        new Solution3700().zigZagArrays(n, l, r);
    }

    private static final int MOD = 10_0000_0007;

    public int zigZagArrays(int n, int l, int r) {
        int[] a = zigZagArraysInit(l, r);
        List<Integer> coef = berlekampMassey(a);
        int k = coef.size();
        int[] c = new int[k];
        for (int i = 0; i < k; i++) {
            c[i] = coef.get(k - 1 - i); // 注意 kitamasa 入参的顺序
        }
        return kitamasa(c, a, n - 2);
    }

    private int[] zigZagArraysInit(int l, int r) {
        int k = r - l + 1;
        int[] f = new int[k];
        Arrays.fill(f, 1);
        int[] a = new int[k * 2]; // 注意 a 不包含 n = 0 和 n = 1 的项,所以 kitamasa 传入的是 n - 2
        for (int i = 0; i < a.length; i++) {
            long pre = 0;
            long s = 0;
            for (int j = 0; j < k; j++) {
                int v = f[j];
                f[j] = (int) (pre % MOD);
                pre += v;
                s += f[j];
            }
            a[i] = (int) (s * 2 % MOD);
            reverse(f);
        }
        return a;
    }

    // 给定数列的前 m 项 a，返回符合 a 的最短常系数齐次线性递推式的系数 coef（模 MOD 意义下）
    // 设 coef 长为 k，当 n >= k 时，有递推式：
    // f(n) = coef[0]*f(n-1) + coef[1]*f(n-2) + ... + coef[k-1]*f(n-k)
    // 初始值 f(n) = a[n] (0 <= n < k)
    // 时间复杂度 O(m^2)，其中 m 是 a 的长度
    private List<Integer> berlekampMassey(int[] a) {
        List<Integer> coef = new ArrayList<>();
        List<Integer> preC = new ArrayList<>();
        int preI = -1;
        int preD = 0;

        for (int i = 0; i < a.length; i++) {
            // d = a[i] - 递推式算出来的值
            long d = a[i];
            for (int j = 0; j < coef.size(); j++) {
                d = (d - (long) coef.get(j) * a[i - 1 - j]) % MOD;
            }
            if (d == 0) {
                continue;
            }
            // 首次算错, 初始化 coef 为 i + 1 个 0
            if (preI < 0) {
                coef = new ArrayList<>(Collections.nCopies(i + 1, 0));
                preI = i;
                preD = (int) d;
                continue;
            }
            int bias = i - preI;
            int oldLen = coef.size();
            int newLen = bias + preC.size();
            List<Integer> tmp = null;
            if (newLen > oldLen) { // 递推式变长了
                tmp = new ArrayList<>(coef);
                coef.addAll(Collections.nCopies(newLen - oldLen, 0));
            }

            // 历史错误为 preD = a[preI] - sum_j preC[j]*a[preI-1-j]
            // 现在 a[i] = sum_j coef[j]*a[i-1-j] + d
            // 联立得 a[i] = sum_j coef[j]*a[i-1-j] + d/preD * (a[preI] - sum_j preC[j]*a[preI-1-j])
            // 其中 a[preI] 的系数 d/preD 位于当前（i）的 bias-1 = i-preI-1 处

            long delta = d * pow(preD, MOD - 2) % MOD;
            coef.set(bias - 1, (int) ((coef.get(bias - 1) + delta) % MOD));
            for (int j = 0; j < preC.size(); j++) {
                coef.set(bias + j, (int) ((coef.get(bias + j) - delta * preC.get(j)) % MOD));
            }

            if (newLen > oldLen) {
                preC = tmp;
                preI = i;
                preD = (int) d;
            }
        }
        // 计算完后，可能 coef 的末尾有 0，这些 0 不能去掉
        // 比如数列 (1,2,4,2,4,2,4,...) 的系数为 [0,1,0]，表示 f(n) = 0*f(n-1) + 1*f(n-2) + 0*f(n-3) = f(n-2)   (n >= 3)
        // 如果把末尾的 0 去掉，变成 [0,1]，就表示 f(n) = 0*f(n-1) + f(n-2) = f(n-2)   (n >= 2)
        // 看上去一样，但按照这个式子算出来的数列是错误的 (1,2,1,2,1,2,...)
        return coef;
    }

    // 给定常系数齐次线性递推式 f(n) = coef[k-1] * f(n-1) + ... + coef[0] * f(n-k)
    // 以及初始值 f(i) = a[i] (0 <= i < k)
    // 返回 f(n) % MOD，其中参数 n 从 0 开始
    // 注意 coef 的顺序
    // 时间复杂度 O(k^2 log n)，其中 k 是 coef 的长度
    private int kitamasa(int[] coef, int[] a, long n) {
        if (n < a.length) {
            return a[(int) n] % MOD;
        }
        int k = coef.length;
        // 特判 k = 0, 1 的情况
        if (k == 0) {
            return 0;
        }
        if (k == 1) {
            return (int) ((long) a[0] * pow(coef[0], n) % MOD);
        }

        // 计算 resC，以表出 f(n) = resC[k-1] * a[k-1] + ... + resC[0] * a[0]
        int[] resC = new int[k];
        int[] c = new int[k];
        resC[0] = c[1] = 1;
        for (; n > 0; n /= 2) {
            if (n % 2 > 0) {
                resC = compose(coef, c, resC);
            }
            // 由于会修改 compose 的第三个参数，这里把 c 复制一份再传入
            c = compose(coef, c, c.clone());
        }

        long ans = 0;
        for (int i = 0; i < k; i++) {
            ans = (ans + (long) resC[i] * a[i]) % MOD;
        }

        return (int) ((ans + MOD) % MOD); // 保证返回值非负
    }

    // 已知 f(n) 的各项系数为 a，f(m) 的各项系数为 b
    // 计算并返回 f(n+m) 的各项系数 c
    private int[] compose(int[] coef, int[] a, int[] b) {
        int k = a.length;
        int[] c = new int[k];
        for (int v : a) {
            for (int j = 0; j < k; j++) {
                c[j] = (int) ((c[j] + (long) v * b[j]) % MOD);
            }
            // 原地计算下一组系数，比如已知 f(4) 的各项系数，现在要计算 f(5) 的各项系数
            // 倒序遍历，避免提前覆盖旧值
            long bk1 = b[k - 1];
            for (int i = k - 1; i > 0; i--) {
                b[i] = (int) ((b[i - 1] + bk1 * coef[i]) % MOD);
            }
            b[0] = (int) (bk1 * coef[0] % MOD);
        }
        return c;
    }

    private int pow(long x, long n) {
        long res = 1;
        for (; n > 0; n /= 2) {
            if (n % 2 > 0) {
                res = res * x % MOD;
            }
            x = x * x % MOD;
        }
        return (int) res;
    }

    private void reverse(int[] a) {
        for (int i = 0, j = a.length - 1; i < j; i++, j--) {
            int tmp = a[i];
            a[i] = a[j];
            a[j] = tmp;
        }
    }

    public int zigZagArrays2(int n, int l, int r) {
        int k = r - l + 1;
        long[][] m = new long[k][k];
        for (int i = 0; i < k; i++) {
            for (int j = 0; j < i; j++) {
                m[i][j] = 1;
            }
        }

        long[][] f1 = new long[k][1];
        for (int i = 0; i < k; i++) {
            f1[i][0] = 1;
        }

        long[][] fn = powMul(m, n - 1, f1);

        long ans = 0;
        for (long[] row : fn) {
            ans += row[0];
        }
        return (int) (ans * 2 % MOD);
    }

    public int zigZagArrays1(int n, int l, int r) {
        int k = r - l + 1;
        long[][] m = new long[k * 2][k * 2];
        for (int i = 0; i < k; i++) {
            for (int j = 0; j < i; j++) {
                m[i][k + j] = 1;
            }
            for (int j = i + 1; j < k; j++) {
                m[k + i][j] = 1;
            }
        }

        long[][] f1 = new long[k * 2][1];
        for (int i = 0; i < k * 2; i++) {
            f1[i][0] = 1;
        }

        long[][] fn = powMul(m, n - 1, f1);

        long ans = 0;
        for (long[] row : fn) {
            ans += row[0];
        }
        return (int) (ans % MOD);
    }

    // a^n*f0
    private long[][] powMul(long[][] a, int n, long[][] f0) {
        long[][] res = f0;
        while (n > 0) {
            if ((n & 1) > 0) {
                res = mul(a, res);
            }
            a = mul(a, a);
            n >>= 1;
        }
        return res;
    }

    // 返回矩阵a和矩阵b相乘的结果
    private long[][] mul(long[][] a, long[][] b) {
        long[][] c = new long[a.length][b[0].length];
        for (int i = 0; i < a.length; i++) {
            for (int k = 0; k < a[i].length; k++) {
                if (a[i][k] == 0) {
                    continue;
                }
                for (int j = 0; j < b[k].length; j++) {
                    c[i][j] = (c[i][j] + a[i][k] * b[k][j]) % MOD;
                }
            }
        }
        return c;
    }


}
