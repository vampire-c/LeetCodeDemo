package leetcode.problems;

import java.util.Arrays;

/*
4150. 统计好数组的数目
给你一个长度为 n 的整数数组 nums。
将 每个 nums[i] 替换为区间 [1, nums[i]]（含两端）内的任意整数。
如果一个数组中任意一对 相邻 元素的 绝对差 都 至多 为 1，则称该数组为 好数组。长度为 1 的数组一定是好数组。
返回可以得到的 不同 好数组的数目。
由于答案可能很大，请返回答案对 109 + 7 取模 的结果。
 */
class Solution4150 {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 100, 3};
        new Solution4150().countGoodArrays(nums);
    }

    public int countGoodArrays(int[] nums) {
        int MOD = 10_0000_0007;
        int n = nums.length;
        int max = 0;
        for (int num : nums) {
            max = Math.max(max, num);
        }

        int[] f = new int[max + 2];
        for (int i = 1; i <= nums[0]; i++) {
            f[i] = 1;
        }

        for (int i = 1; i < n; i++) {
            int x = nums[i];
            int pre = 0;
            for (int j = 1; j <= x; j++) {
                int tmp = f[j];
                f[j] = (int) (((long) pre + f[j] + f[j + 1]) % MOD);
                pre = tmp;
            }
            if (x < nums[i - 1]) {
                Arrays.fill(f, x + 1, nums[i - 1] + 1, 0);
            }
        }

        long ans = 0;
        for (int j = 1; j <= nums[n - 1]; j++) {
            ans += f[j];
        }
        return (int) (ans % MOD);
    }

    public int countGoodArrays1(int[] nums) {
        int MOD = 10_0000_0007;
        int n = nums.length;
        int max = nums.length;
        for (int num : nums) {
            max = Math.max(max, num);
        }
        int[][] f = new int[n][max + 2];
        for (int j = 1; j <= nums[0]; j++) {
            f[0][j] = 1;
        }

        for (int i = 1; i < n; i++) {
            for (int j = 1; j < nums[i]; j++) {
                f[i][j] = (int) (((long) f[i - 1][j - 1] + f[i - 1][j] + f[i - 1][j + 1]) % MOD);
            }
        }

        long ans = 0;
        for (int j = 1; j <= nums[n - 1]; j++) {
            ans += f[n - 1][j];
        }
        return (int) (ans % MOD);
    }

}
