package leetcode.problems;

/*
给你一个整数数组 coins 表示不同面额的硬币，另给你一个整数 k 。
你有无限量的每种面额的硬币。但是，你 不能 组合使用不同面额的硬币。
返回使用这些硬币能制造的 第 k^th 小 金额。
 */
class Solution3116 {
    public static void main(String[] args) {
        int[] coins = {3, 6, 9};
        new Solution3116().findKthSmallest(coins, 3);
    }

    public long findKthSmallest(int[] coins, int k) {
        int n = 0;
        int mn = Integer.MAX_VALUE;
        next:
        for (int x : coins) {
            for (int j = 0; j < n; j++) {
                if (x % coins[j] == 0) {
                    continue next;
                }
            }
            coins[n++] = x;
            mn = Math.min(mn, x);
        }
        long[] subsetLcm = new long[1 << n];
        subsetLcm[0] = 1;
        for (int i = 0; i < n; i++) {
            int bit = 1 << i;
            for (int mask = 0; mask < bit; mask++) {
                subsetLcm[bit | mask] = lcm(subsetLcm[mask], coins[i]);
            }
        }
        for (int i = 1; i < subsetLcm.length; i++) {
            if (Integer.bitCount(i) % 2 == 0) {
                subsetLcm[i] *= -1;
            }
        }
        long left = k - 1;
        long right = (long) mn * k;
        while (left + 1 < right) {
            long mid = left + (right - left) / 2;
            if (check(mid, subsetLcm, k)) {
                right = mid;
            } else {
                left = mid;
            }
        }
        return right;
    }

    private boolean check(long m, long[] subsetLcm, int k) {
        long cnt = 0;
        for (int i = 1; i < subsetLcm.length; i++) {
            cnt += m / subsetLcm[i];
        }
        return cnt >= k;
    }

    private long gcd(long a, long b) {
        while (a != 0) {
            long tmp = a;
            a = b % a;
            b = tmp;
        }
        return b;
    }

    private long lcm(long a, long b) {
        return a / gcd(a, b) * b;
    }


    public long findKthSmallest2(int[] coins, int k) {
        long[] subsetLcm = new long[1 << coins.length];
        subsetLcm[0] = 1;
        for (int i = 0; i < coins.length; i++) {
            int bit = 1 << i;
            for (int mask = 0; mask < bit; mask++) {
                subsetLcm[bit | mask] = lcm2(subsetLcm[mask], coins[i]);
            }
        }
        int mn = Integer.MAX_VALUE;
        for (int x : coins) {
            mn = Math.min(mn, x);
        }
        long left = k - 1;
        long right = (long) mn * k;
        while (left + 1 < right) {
            long mid = left + (right - left) / 2;
            if (check2(mid, subsetLcm, k)) {
                right = mid;
            } else {
                left = mid;
            }
        }
        return right;
    }

    private boolean check2(long m, long[] subsetLcm, int k) {
        long cnt = 0;
        for (int i = 1; i < subsetLcm.length; i++) {
            cnt += Integer.bitCount(i) % 2 == 1 ? m / subsetLcm[i] : -m / subsetLcm[i];
        }
        return cnt >= k;
    }

    private long gcd2(long a, long b) {
        while (a != 0) {
            long tmp = a;
            a = b % a;
            b = tmp;
        }
        return b;
    }

    private long lcm2(long a, long b) {
        return a / gcd2(a, b) * b;
    }


    public long findKthSmallest1(int[] coins, int k) {
        int mn = Integer.MAX_VALUE;
        for (int x : coins) {
            mn = Math.min(mn, x);
        }
        long left = k - 1;
        long right = (long) mn * k;
        while (left + 1 < right) {
            long mid = left + (right - left) / 2;
            if (check1(mid, coins, k)) {
                right = mid;
            } else {
                left = mid;
            }
        }
        return right;
    }

    private boolean check1(long m, int[] coins, int k) {
        long cnt = 0;
        next:
        for (int i = 1; i < (1 << coins.length); i++) {
            long lcmRes = 1;
            for (int j = 0; j < coins.length; j++) {
                if ((i >> j & 1) == 1) {
                    lcmRes = lcm1(lcmRes, coins[j]);
                    if (lcmRes > m) {
                        continue next;
                    }
                }
            }
            cnt += Integer.bitCount(i) % 2 == 1 ? m / lcmRes : -m / lcmRes;
        }
        return cnt >= k;
    }

    private long gcd1(long a, long b) {
        while (a != 0) {
            long tmp = a;
            a = b % a;
            b = tmp;
        }
        return b;
    }

    private long lcm1(long a, long b) {
        return a / gcd1(a, b) * b;
    }

}
