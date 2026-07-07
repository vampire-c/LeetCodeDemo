package leetcode.problems;

/*
给你三个整数 n、m 和 k。

有两根长度分别为 n 和 m 单位的木材，需要通过三辆卡车运输。每辆卡车最多只能装载一根长度 不超过 k 单位的木材。

你可以将木材切成更小的段，其中将长度为 x 的木材切割成长度为 len1 和 len2 的段的成本为 cost = len1 * len2，并且满足 len1 + len2 = x。

返回将木材分配到卡车上的 最小总成本 。如果木材不需要切割，总成本为 0。
 */
class Solution3560 {

    public static void main(String[] args) {
        new Solution3560().minCuttingCost(1, 4, 2);
    }

    public long minCuttingCost(int n, int m, int k) {
        long ans = 0;
        int t = 0;
        if (n > k) {
            t = n - k;
            ans += (long) t * (n - t);
        }
        if (m > k) {
            t = m - k;
            ans += (long) t * (m - t);
        }
        return ans;
    }
}