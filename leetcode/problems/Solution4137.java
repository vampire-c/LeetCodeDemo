package leetcode.problems;

import java.util.*;

/*
4137. 通过反转前缀对数组排序 II
给你一个长度为 n 的整数数组 nums，其中 nums 是区间 [0, n - 1] 内所有整数的一个 排列。
另给你两个长度相同的整数数组 pre 和 cost。
每次操作，选择一个下标 i，反转 nums 的 前 pre[i] 个元素，代价为 cost[i]。你可以执行任意次操作。
例如，反转 [3, 0, 2, 1] 的前 3 个元素，得到 [2, 0, 3, 1]。
返回将数组按 升序 排列所需的 最小总代价。如果 无法 对数组完成排序，则返回 -1。
数组的 前缀 由其前 x 个元素组成，其中 1 <= x <= n。
排列 是将一个数组的所有元素重新排列后得到的序列。
 */
class Solution4137 {
    public static void main(String[] args) {
        int[] nums = new int[]{3, 2, 0, 1};
        int[] pre = new int[]{2, 3, 4};
        int[] cost = new int[]{2, 3, 7};
        new Solution4137().sortArray(nums, pre, cost);
    }

    public int sortArray(int[] nums, int[] pre, int[] cost) {
        int n = nums.length;
        List<Integer> start = new ArrayList<>(n);
        for (int x : nums) {
            start.add(x);
        }

        List<Integer> target = new ArrayList<>(n);
        for (int i = 0; i < n; i++) {
            target.add(i);
        }

        Map<List<Integer>, Integer> dis = new HashMap<>();
        record Pair(int d, List<Integer> x) {
        }
        PriorityQueue<Pair> pq = new PriorityQueue<>((a, b) -> a.d - b.d);
        dis.put(start, 0);
        pq.offer(new Pair(0, start));

        while (!pq.isEmpty()) {
            Pair top = pq.poll();
            int d = top.d;
            List<Integer> x = top.x;
            if (x.equals(target)) {
                return d;
            }
            if (d > dis.get(x)) {
                continue;
            }

            for (int i = 0; i < pre.length; i++) {
                List<Integer> y = new ArrayList<>(x);
                Collections.reverse(y.subList(0, pre[i]));
                int newD = d + cost[i];
                if (newD < dis.getOrDefault(y, Integer.MAX_VALUE)) {
                    dis.put(y, newD);
                    pq.offer(new Pair(newD, y));
                }
            }
        }

        return -1;
    }
}
