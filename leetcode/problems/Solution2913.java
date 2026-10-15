package leetcode.problems;

import java.util.*;

/*
2913. 子数组不同元素数目的平方和 I
给你一个下标从 0 开始的整数数组 nums 。
定义 nums 一个子数组的 不同计数 值如下：
令 nums[i..j] 表示 nums 中所有下标在 i 到 j 范围内的元素构成的子数组（满足 0 <= i <= j < nums.length ），那么我们称子数组 nums[i..j] 中不同值的数目为 nums[i..j] 的不同计数。
请你返回 nums 中所有子数组的 不同计数 的 平方 和。
子数组指的是一个数组里面一段连续 非空 的元素序列。

 */
class Solution2913 {
    public static void main(String[] args) {
        List<Integer> nums = new ArrayList<>();
        nums.add(1);
        nums.add(2);
        nums.add(1);
        new Solution2913().sumCounts(nums);
    }

    public int sumCounts(List<Integer> nums) {
        int n = nums.size();
        int res = 0;
        for (int i = 0; i < n; i++) {
            Set<Integer> set = new HashSet<>();
            for (int j = i; j < n; j++) {
                set.add(nums.get(j));
                res += set.size() * set.size();
            }
        }
        return res;
    }

    private long[] sum;
    private int[] todo;

    public int sumCounts1(List<Integer> nums) {
        int n = nums.size();
        sum = new long[n * 4];
        todo = new int[n * 4];
        long ans = 0;
        long s = 0;
        Map<Integer, Integer> last = new HashMap<>();
        for (int i = 1; i <= n; i++) {
            int x = nums.get(i - 1);
            int j = last.getOrDefault(x, 0);
            s += queryAndAdd1(1, 1, n, j + 1, i) * 2 + i - j;
            ans = (ans + s) % 10_0000_0007;
            last.put(x, i);
        }
        return (int) ans;
    }

    private void do_(int o, int l, int r, int add) {
        sum[o] += (long) add * (r - l + 1);
        todo[o] += add;
    }

    private long queryAndAdd1(int o, int l, int r, int L, int R) {
        if (L <= l && r <= R) {
            long res = sum[o];
            do_(o, l, r, 1);
            return res;
        }

        int m = (l + r) / 2;
        int add = todo[o];
        if (add != 0) {
            do_(o * 2, l, m, add);
            do_(o * 2 + 1, m + 1, r, add);
            todo[o] = 0;
        }

        long res = 0;
        if (L <= m) {
            res += queryAndAdd1(o * 2, l, m, L, R);
        }
        if (m < R) {
            res += queryAndAdd1(o * 2 + 1, m + 1, r, L, R);
        }
        sum[o] = sum[o * 2] + sum[o * 2 + 1];
        return res;
    }

}
