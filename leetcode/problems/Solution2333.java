package leetcode.problems;

import java.util.Arrays;

/*
2333. 最小差值平方和
给你两个下标从 0 开始的整数数组 nums1 和 nums2 ，长度为 n 。
数组 nums1 和 nums2 的 差值平方和 定义为所有满足 0 <= i < n 的 (nums1[i] - nums2[i])2 之和。
同时给你两个正整数 k1 和 k2 。你可以将 nums1 中的任意元素 +1 或者 -1 至多 k1 次。
类似的，你可以将 nums2 中的任意元素 +1 或者 -1 至多 k2 次。
请你返回修改数组 nums1 至多 k1 次且修改数组 nums2 至多 k2 次后的最小 差值平方和 。
注意：你可以将数组中的元素变成 负 整数。
 */
class Solution2333 {
    public static void main(String[] args) {
        int[] nums1 = new int[]{1, 2, 3, 4};
        int[] nums2 = new int[]{2, 10, 20, 19};
        int k1 = 0;
        int k2 = 0;
        new Solution2333();
    }

    public long minSumSquareDiff(int[] nums1, int[] nums2, int k1, int k2) {
        int n = nums1.length;
        int k = k1 + k2;
        long ans = 0;
        long sum = 0;
        for (int i = 0; i < n; i++) {
            nums1[i] = Math.abs(nums1[i] - nums2[i]);
            sum += nums1[i];
            ans += (long) nums1[i] * nums1[i];
        }
        if (sum <= k) {
            return 0; // 所有 nums1[i] 均可为 0
        }

        Arrays.sort(nums1);
        for (int i = n - 1; ; i--) {
            int m = n - i;
            long v = nums1[i];
            long c = m * (v - (i > 0 ? nums1[i - 1] : 0));
            ans -= v * v; // 撤销上面的 ans += nums1[i] * nums1[i]
            if (c < k) {
                k -= c;
                continue;
            }
            v -= k / m;
            return ans + k % m * (v - 1) * (v - 1) + (m - k % m) * v * v;
        }

    }
}
