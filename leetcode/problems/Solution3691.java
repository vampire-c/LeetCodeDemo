package leetcode.problems;

import java.util.PriorityQueue;

/*
3691. 最大子数组总值 II
给你一个长度为 n 的整数数组 nums 和一个整数 k。
你必须从 nums 中选择 恰好 k 个 不同 的 子数组 nums[l..r]。子数组可以重叠，但同一个子数组（相同的 l 和 r）不能 被选择超过一次。
子数组 nums[l..r] 的 值 定义为：max(nums[l..r]) - min(nums[l..r])。
总值 是所有被选子数组的 值 之和。
返回你能实现的 最大 可能总值。
子数组 是数组中连续的 非空 元素序列。
 */
class Solution3691 {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 3, 2};
        int k = 2;
        new Solution3691().maxTotalValue(nums, k);
    }

    public long maxTotalValue(int[] nums, int k) {
        int n = nums.length;
        ST st = new ST(nums);

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> b[0] - a[0]);
        for (int i = 0; i < n; i++) {
            pq.add(new int[]{st.query(i, n), i, n});
        }

        long ans = 0;
        while (k-- > 0 && pq.peek()[0] > 0) {
            int[] top = pq.poll();
            ans += top[0];
            top[2]--;
            top[0] = st.query(top[1], top[2]);
            pq.add(top);
        }
        return ans;
    }
}

class ST {
    private final int[][] stMin;
    private final int[][] stMax;

    public ST(int[] a) {
        int n = a.length;
        int w = 32 - Integer.numberOfLeadingZeros(n);
        stMin = new int[w][n];
        stMax = new int[w][n];

        for (int j = 0; j < n; j++) {
            stMin[0][j] = a[j];
            stMax[0][j] = a[j];
        }

        for (int i = 1; i < w; i++) {
            for (int j = 0; j + (1 << i) <= n; j++) {
                stMin[i][j] = Math.min(stMin[i - 1][j], stMin[i - 1][j + (1 << (i - 1))]);
                stMax[i][j] = Math.max(stMax[i - 1][j], stMax[i - 1][j + (1 << (i - 1))]);
            }
        }

    }

    public int query(int l, int r) {
        int k = 31 - Integer.numberOfLeadingZeros(r - l);
        int mn = Math.min(stMin[k][l], stMin[k][r - (1 << k)]);
        int mx = Math.max(stMax[k][l], stMax[k][r - (1 << k)]);
        return mx - mn;
    }
}
