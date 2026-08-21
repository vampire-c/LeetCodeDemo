package leetcode.problems;

import java.util.Arrays;

/*
给你一个下标从 0 开始、由 n 个整数组成的数组 nums 和一个整数 target 。
的初始位置在下标 0 。在一步操作中，你可以从下标 i 跳跃到任意满足下述条件的下标 j ：
0 <= i < j < n
-target <= nums[j] - nums[i] <= target
返回到达下标 n - 1 处所需的 最大跳跃次数 。
如果无法到达下标 n - 1 ，返回 -1 。
 */
class Solution2770 {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 3, 6, 4, 1, 2};
        new Solution2770().maximumJumps(nums, 2);
    }

    private int[] tree;

    public int maximumJumps(int[] nums, int target) {
        int n = nums.length;
        int[] sorted = nums.clone();// 用于离散化
        Arrays.sort(sorted);
        tree = new int[2 << (32 - Integer.numberOfLeadingZeros(n - 1))];
        Arrays.fill(tree, Integer.MIN_VALUE);
        // nums[0]对应的f[0]=0
        update(1, 0, n - 1, lowerBound(sorted, nums[0]), 0);
        for (int j = 1; ; j++) {
            int l = lowerBound(sorted, (long) nums[j] - target);// >=nums[j]-target的第一个数
            int r = lowerBound(sorted, (long) nums[j] + target + 1) - 1;// <=nums[j]+target的最后一个数
            // query 返回满足 nums[j]-target<=nums[i]<=nums[j]+target的最大的f[i]
            int fj = query(1, 0, n - 1, l, r) + 1;
            if (j == n - 1) {
                return fj < 0 ? -1 : fj;
            }
            update(1, 0, n - 1, lowerBound(sorted, nums[j]), fj);
        }
    }

    private void update(int node, int l, int r, int i, int val) {
        if (l == r) {
            tree[node] = val;
            return;
        }
        int m = (l + r) / 2;
        if (i <= m) {
            update(node * 2, l, m, i, val);
        } else {
            update(node * 2 + 1, m + 1, r, i, val);
        }
        tree[node] = Math.max(tree[node * 2], tree[node * 2 + 1]);
    }

    private int query(int node, int l, int r, int ql, int qr) {
        if (ql <= l && r <= qr) {
            return tree[node];
        }
        int m = (l + r) / 2;
        if (qr <= m) {
            return query(node * 2, l, m, ql, qr);
        }
        if (ql > m) {
            return query(node * 2 + 1, m + 1, r, ql, qr);
        }
        return Math.max(
                query(node * 2, l, m, ql, qr),
                query(node * 2 + 1, m + 1, r, ql, qr)
        );
    }

    private int lowerBound(int[] nums, long target) {
        int left = -1;
        int right = nums.length;
        while (left + 1 < right) {
            int mid = (left + right) >>> 1;
            if (nums[mid] >= target) {
                right = mid;
            } else {
                left = mid;
            }
        }
        return right;
    }

    public int maximumJumps2(int[] nums, int target) {
        int n = nums.length;
        int[] f = new int[n];
        for (int j = 1; j < n; j++) {
            f[j] = Integer.MIN_VALUE;
            for (int i = 0; i < j; i++) {
                if (Math.abs(nums[i] - nums[j]) <= target) {
                    f[j] = Math.max(f[j], f[i] + 1);
                }
            }
        }
        return f[n - 1] < 0 ? -1 : f[n - 1];
    }

    public int maximumJumps1(int[] nums, int target) {
        int n = nums.length;
        int[] memo = new int[n];
        int ans = dfs1(n - 1, nums, target, memo);
        return ans < 0 ? -1 : ans;
    }

    public int dfs1(int n, int[] nums, int target, int[] memo) {
        if (n == 0) return 0;
        if (memo[n] != 0) return memo[n];
        int ans = Integer.MIN_VALUE;
        for (int i = 0; i < n; i++) {
            if (Math.abs(nums[i] - nums[n]) <= target) {
                ans = Math.max(ans, dfs1(i, nums, target, memo) + 1);
            }
        }
        memo[n] = ans;
        return ans;
    }
}
