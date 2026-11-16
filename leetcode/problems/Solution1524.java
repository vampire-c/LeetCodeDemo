package leetcode.problems;

/*
1524. 和为奇数的子数组数目
给你一个整数数组 arr 。请你返回和为 奇数 的子数组数目。
由于答案可能会很大，请你将结果对 10^9 + 7 取余后返回。
 */
class Solution1524 {
    public static void main(String[] args) {
        int[] arr = new int[]{1, 3, 5};
        new Solution1524().numOfSubarrays(arr);
    }

    final int MOD = 10_0000_0007;

    public int numOfSubarrays(int[] arr) {
        int[] cnt = new int[2];
        int s = 0;
        long ans = 0;
        for (int x : arr) {
            cnt[s]++;
            s = (s + x) & 1; // &1 比 %2 快
            ans += cnt[s ^ 1];
        }
        return (int) (ans % MOD);
    }

    public int numOfSubarrays2(int[] arr) {
        int[] cnt = new int[]{1, 0}; // s[0] = 0 出现一次
        int s = 0;
        long ans = 0;
        for (int x : arr) {
            s = (s + x) & 1; // &1 比 %2 快
            ans += cnt[s ^ 1];
            cnt[s]++;
        }
        return (int) (ans % MOD);
    }

    public int numOfSubarrays1(int[] arr) {
        int[] sum = new int[arr.length + 1];
        for (int i = 0; i < arr.length; i++) {
            sum[i + 1] = (sum[i] + arr[i]) % 2;
        }

        // cnt[0] 统计偶数 s[i] 的个数
        // cnt[1] 统计奇数 s[i] 的个数
        int[] cnt = new int[2];
        long ans = 0;
        for (int s : sum) {
            ans += cnt[s ^ 1]; // 在 s 左边的奇偶性不同于 s 的个数
            cnt[s]++;
        }
        return (int) (ans % MOD);
    }
}
