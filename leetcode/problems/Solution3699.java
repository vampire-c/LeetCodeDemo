package leetcode.problems;


import java.util.Arrays;

class Solution3699 {
    public static void main(String[] args) {
        int n = 3;
        int l = 4;
        int r = 5;
        new Solution3699().zigZagArrays(n, l, r);
    }

    private final int MOD = 10_0000_0007;

    public int zigZagArrays(int n, int l, int r) {
        int k = r - l + 1;
        int[] ints = new int[k];
        Arrays.fill(ints, 1);

        for (int i = 1; i < n; i++) {
            long pre = 0;
            for (int j = 0; j < k; j++) {
                int v = ints[j];
                ints[j] = (int) (pre % MOD);
                pre += v;
            }
            reverse(ints);
        }
        long ans = 0;
        for (int i : ints) {
            ans += i;
        }
        return (int) (ans * 2 % MOD);
    }

    private void reverse(int[] ints) {
        for (int l = 0, r = ints.length - 1; l < r; l++, r--) {
            int tmp = ints[l];
            ints[l] = ints[r];
            ints[r] = tmp;
        }
    }


    public int zigZagArrays3(int n, int l, int r) {
        int k = r - l + 1;
        int[] ints = new int[k];
        Arrays.fill(ints, 1);

        for (int i = 1; i < n; i++) {
            if (i % 2 > 0) {
                long pre = 0;
                for (int j = 0; j < k; j++) {
                    int v = ints[j];
                    ints[j] = (int) (pre % MOD);
                    pre += v;
                }
            } else {
                long suf = 0;
                for (int j = k - 1; j >= 0; j--) {
                    int v = ints[j];
                    ints[j] = (int) (suf % MOD);
                    suf += v;
                }
            }
        }
        long ans = 0;
        for (int i : ints) {
            ans += i;
        }
        return (int) (ans * 2 % MOD);
    }

    public int zigZagArrays2(int n, int l, int r) {
        int k = r - l + 1;
        int[] f0 = new int[k]; // 后两个数递增
        int[] f1 = new int[k]; // 后两个数递减
        Arrays.fill(f0, 1);
        Arrays.fill(f1, 1);

        for (int i = 2; i <= n; i++) {
            long pre = 0;
            for (int j = 0; j < k; j++) {
                int v = f1[j];
                f1[j] = (int) (pre % MOD);
                pre += v;
            }

            long suf = 0;
            for (int j = k - 1; j >= 0; j--) {
                int v = f0[j];
                f0[j] = (int) (suf % MOD);
                suf += v;
            }

            int[] tmp = f0;
            f0 = f1;
            f1 = tmp;
        }

        long ans = 0;
        for (int j = 0; j < k; j++) {
            ans += f0[j] + f1[j];
        }
        return (int) (ans % MOD);
    }

    public int zigZagArrays1(int n, int l, int r) {
        int k = r - l + 1;
        int[] f0 = new int[k]; // 后两个数递增
        int[] f1 = new int[k]; // 后两个数递减
        Arrays.fill(f0, 1);
        Arrays.fill(f1, 1);
        long[] s0 = new long[k + 1];
        long[] s1 = new long[k + 1];

        for (int i = 2; i <= n; i++) {
            for (int j = 0; j < k; j++) {
                s0[j + 1] = s0[j] + f0[j];
                s1[j + 1] = s1[j] + f1[j];
            }
            for (int j = 0; j < k; j++) {
                f0[j] = (int) (s1[j] % MOD);
                f1[j] = (int) ((s0[k] - s0[j + 1]) % MOD);
            }
        }

        long ans = 0;
        for (int j = 0; j < k; j++) {
            ans += f0[j] + f1[j];
        }
        return (int) (ans % MOD);
    }
}
