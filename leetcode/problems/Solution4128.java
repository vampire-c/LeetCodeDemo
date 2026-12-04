package leetcode.problems;

import java.util.ArrayList;
import java.util.List;

/*
4128. 查询子数组加权和
给你一个长度为 n 的整数数组 nums 和一个二维整数数组 queries。
按顺序处理这些查询：
  [1, idxi, vali]：将 nums[idxi] 设置为 vali。
  [2, li, ri]：计算从 li 到 ri（闭区间）的 子数组 的 加权和 ：nums[li] + 2 * nums[li + 1] + ... + (ri - li + 1) * nums[ri]。
返回一个整数数组，按顺序包含所有类型 2 查询的结果。
子数组 是数组中连续的 非空 元素序列。
 */
class Solution4128 {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 3, 4, 5};
        int[][] queries = new int[][]{{2, 0, 2}, {1, 2, 6}, {2, 1, 3}, {2, 3, 4}};
        new Solution4128().rangeWeightedSum(nums, queries);
    }

    public List<Long> rangeWeightedSum(int[] nums, int[][] queries) {
        int n = nums.length;
        FenwickTree4128 t1 = new FenwickTree4128(n);
        FenwickTree4128 t2 = new FenwickTree4128(n);
        for (int i = 0; i < n; i++) {
            t1.update(i + 1, nums[i]);
            t2.update(i + 1, (long) (i + 1) * nums[i]);
        }
        List<Long> ans = new ArrayList<>();
        for (int[] q : queries) {
            if (q[0] == 1) {
                int i = q[1];
                int v = q[2];
                long delta = v - nums[i];
                t1.update(i + 1, delta);
                t2.update(i + 1, (long) (i + 1) * delta);
                nums[i] = v;
            } else {
                int l = q[1];
                int r = q[2];
                long s1 = t1.query(l + 1, r + 1);
                long s2 = t2.query(l + 1, r + 1);
                ans.add(s2 - (long) l * s1);
            }
        }
        return ans;
    }
}

class FenwickTree4128 {
    private final long[] tree;

    public FenwickTree4128(int n) {
        tree = new long[n + 1];
    }

    public void update(int i, long val) {
        for (; i < tree.length; i += i & -i) {
            tree[i] += val;
        }
    }

    public long pre(int i) {
        long res = 0;
        for (; i > 0; i &= i - 1) {
            res += tree[i];
        }
        return res;
    }

    public long query(int l, int r) {
        return pre(r) - pre(l - 1);
    }
}
