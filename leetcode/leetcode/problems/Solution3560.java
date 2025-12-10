package leetcode.problems;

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