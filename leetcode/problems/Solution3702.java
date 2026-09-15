package leetcode.problems;

/*
给你一个整数数组 nums。
返回 nums 中 按位异或（XOR）计算结果 非零 的 最长子序列 的长度。如果不存在这样的 子序列 ，返回 0 。
子序列 是一个 非空 数组，可以通过从原数组中删除一些或不删除任何元素（不改变剩余元素的顺序）派生而来。
 */
class Solution3702 {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 3};
        new Solution3702().longestSubsequence(nums);
    }

    public int longestSubsequence(int[] nums) {
        int n = nums.length;
        int totalXor = 0;
        boolean allZero = true;
        for (int num : nums) {
            totalXor ^= num;
            if (num > 0) {
                allZero = false;
            }
        }
        if (totalXor > 0) {
            return n;
        }
        return allZero ? 0 : n - 1;
    }

    public int longestSubsequence1(int[] nums) {
        boolean hasNonZero = false;
        int xor = 0;
        for (int num : nums) {
            hasNonZero = hasNonZero || num != 0;
            xor ^= num;
        }
        if (!hasNonZero) {
            return 0; // nums全为0，无解
        }
        int ans = nums.length;
        if (xor == 0) {
            ans--; // 去掉nums的一个非零元素，就可以使xor不为0
        }
        return ans;
    }
}
