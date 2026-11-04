package leetcode.problems;

import java.util.Arrays;
import java.util.Set;

/*
762. 二进制表示中质数个计算置位
给你两个整数 left 和 right ，在闭区间 [left, right] 范围内，统计并返回 计算置位位数为质数 的整数个数。
计算置位位数 就是二进制表示中 1 的个数。
 例如， 21 的二进制表示 10101 有 3 个计算置位。
 */
class Solution0762 {
    public static void main(String[] args) {
        int left = 6;
        int right = 10;
        new Solution0762().countPrimeSetBits(left, right);
    }


    private final int MX = 20;
    private final int[][] comb = new int[MX][MX];
    private final int[] primes = new int[]{2, 3, 5, 7, 11, 13, 17, 19};
    private boolean initialized = false;


    public Solution0762() {
        if (initialized) {
            return;
        }
        initialized = true;

        for (int i = 0; i < MX; i++) {
            comb[i][0] = 1;
            for (int j = 1; j <= i; j++) {
                comb[i][j] = comb[i - 1][j - 1] + comb[i - 1][j];
            }
        }
    }

    public int countPrimeSetBits(int left, int right) {
        return calc(right) - calc(left - 1);
    }

    private int calc(int high) {
        high++;
        int res = 0;
        int ones = 0;
        for (int i = 31 - Integer.numberOfLeadingZeros(high); i >= 0; i--) {
            if ((high >> i & 1) == 0) {
                continue;
            }
            for (int p : primes) {
                int k = p - ones;
                if (k > i) {
                    break;
                }
                if (k >= 0) {
                    res += comb[i][k];
                }
            }
            ones++;
        }
        return res;
    }

    private final Set<Integer> primes2 = Set.of(2, 3, 5, 7, 11, 13, 17, 19);

    public int countPrimeSetBits2(int left, int right) {
        int n = 32 - Integer.numberOfLeadingZeros(right);
        int[][] memo = new int[n][n + 1];
        for (int[] row : memo) {
            Arrays.fill(row, -1);
        }
        return dfs(n - 1, 0, true, true, left, right, memo);
    }

    private int dfs(int i, int cnt1, boolean limitLow, boolean limitHigh, int left, int right, int[][] memo) {
        if (i < 0) {
            return primes2.contains(cnt1) ? 1 : 0;
        }
        if (!limitLow && !limitHigh && memo[i][cnt1] != -1) {
            return memo[i][cnt1];
        }
        int lo = limitLow ? left >> i & 1 : 0;
        int hi = limitHigh ? right >> i & 1 : 1;
        int res = 0;
        for (int d = lo; d <= hi; d++) {
            res += dfs(i - 1, cnt1 + d, limitLow && d == lo, limitHigh && d == hi, left, right, memo);
        }
        if (!limitLow && !limitHigh) {
            memo[i][cnt1] = res;
        }
        return res;
    }

    public int countPrimeSetBits1(int left, int right) {
        int ans = 0;
        for (int x = left; x <= right; x++) {
            if (primes2.contains(Integer.bitCount(x))) {
                ans++;
            }

        }
        return ans;
    }
}
