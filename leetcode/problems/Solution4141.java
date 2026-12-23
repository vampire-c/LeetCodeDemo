package leetcode.problems;

import java.util.Arrays;

/*
4141. 质数差的最长子序列 II
给你一个整数数组 nums。
如果 nums 的一个 子序列 中每一对 相邻 元素之间的 绝对 差值都是一个 质数 ，那么称它为 好的 。
换句话说，如果一个子序列是 [nums[i1], nums[i2], ..., nums[ik]]，其中 i1 < i2 < ... < ik，那么对于每个 2 <= j <= k，abs(nums[ij] - nums[ij-1]) 必须是质数。
仅包含单个元素的子序列总是被认为是好子序列。
返回 nums 的 最长好子序列 的长度。
注意：
  子序列 是指从另一个数组中删除一些或不删除元素，且不改变其余元素顺序而衍生出来的数组。
  质数 是指大于 1 的自然数，且只有 1 和它自身两个因数。
  这里，abs(x - y) 表示 x 与 y 之间的绝对差值。
 */
class Solution4141 {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 4, 6, 10};
        new Solution4141().longestGoodSubsequence(nums);
    }

    private static final int MX = 1000_0001;
    private static final boolean[] isPrime = new boolean[MX];
    private static boolean initialized = false;

    public Solution4141() {
        if (initialized) {
            return;
        }
        initialized = true;
        Arrays.fill(isPrime, true);
        isPrime[0] = isPrime[1] = false;
        for (int i = 2; i * i < MX; i++) {
            if (isPrime[i]) {
                for (int j = i * i; j < MX; j += i) {
                    isPrime[j] = false;
                }
            }
        }
    }

    public int longestGoodSubsequence(int[] nums) {
        int n = nums.length;
        int[] f = new int[n];
        int ans = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (isPrime[Math.abs(nums[i] - nums[j])]) {
                    f[i] = Math.max(f[i], f[j]);
                }
            }
            f[i]++;
            ans = Math.max(ans, f[i]);
        }
        return ans;
    }
}
