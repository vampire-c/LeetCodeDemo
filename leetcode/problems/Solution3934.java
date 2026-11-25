package leetcode.problems;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

/*
3934. 最短唯一子数组
给你一个整数数组 nums 。
找出 nums 中与其他任何 子数组 均 不 相同 的 子数组 的 最小 长度。
返回一个整数，表示此类 子数组 的 最小可能长度 。
子数组 是数组中的一个连续的非空元素序列。
如果两个 子数组 具有相同的长度，并且对应位置的元素也相同，则认为这两个 子数组 是相同的。
 */
class Solution3934 {
    public static void main(String[] args) {
        int[] nums = new int[]{3, 3, 3};
        new Solution3934().smallestUniqueSubarray(nums);
    }

    private final int MOD = 10_7077_7777;
    private final int BASE = (int) 8e8 + new Random().nextInt((int) 1e8);

    private int[] powBase;
    private int[] preHash;

    private int subHash(int l, int r) {
        return (int) ((preHash[r] - (long) preHash[l] * powBase[r - l] % MOD + MOD) % MOD);
    }

    public int smallestUniqueSubarray(int[] nums) {
        int n = nums.length;
        powBase = new int[n + 1];
        preHash = new int[n + 1];
        powBase[0] = 1;
        for (int i = 0; i < n; i++) {
            powBase[i + 1] = (int) ((long) powBase[i] * BASE % MOD);
            preHash[i + 1] = (int) (((long) preHash[i] * BASE + nums[i]) % MOD);
        }

        int left = 0;
        int right = n;
        while (left + 1 < right) {
            int mid = left + (right - left) / 2;
            if (check(mid, n)) {
                right = mid;
            } else {
                left = mid;
            }
        }
        return right;
    }

    private boolean check(int length, int n) {
        Map<Integer, Integer> cnt = new HashMap<>();
        for (int i = length; i <= n; i++) {
            int h = subHash(i - length, i);
            cnt.merge(h, 1, Integer::sum);
        }
        return cnt.containsValue(1);
    }


}
