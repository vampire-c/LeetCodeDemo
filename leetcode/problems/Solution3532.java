package leetcode.problems;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
给你一个整数 n，表示图中的节点数量，这些节点按从 0 到 n - 1 编号。
同时给你一个长度为 n 的整数数组 nums，该数组按 非递减 顺序排序，以及一个整数 maxDiff。
如果满足 |nums[i] - nums[j]| <= maxDiff（即 nums[i] 和 nums[j] 的 绝对差 至多为 maxDiff），则节点 i 和节点 j 之间存在一条 无向边 。
此外，给你一个二维整数数组 queries。对于每个 queries[i] = [ui, vi]，需要判断节点 ui 和 vi 之间是否存在路径。
返回一个布尔数组 answer，其中 answer[i] 等于 true 表示在第 i 个查询中节点 ui 和 vi 之间存在路径，否则为 false。
 */
class Solution3532 {
    public static void main(String[] args) {
        new Solution3532().pathExistenceQueries(
                4,
                new int[]{2, 5, 6, 8},
                2,
                new int[][]{{0, 1}, {0, 2}, {1, 3}, {2, 3}}
        );
    }

    public boolean[] pathExistenceQueries1(int n, int[] nums, int maxDiff, int[][] queries) {
        int[] id = new int[n];
        for (int i = 1; i < n; i++) {
            id[i] = id[i - 1];
            if (nums[i] - nums[i - 1] > maxDiff) {
                id[i]++;
            }
        }
        boolean[] ans = new boolean[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int[] q = queries[i];
            ans[i] = id[q[0]] == id[q[1]];
        }
        return ans;
    }

    public boolean[] pathExistenceQueries(int n, int[] nums, int maxDiff, int[][] queries) {
        List<Integer> idx = new ArrayList<>();
        for (int i = 0; i < n - 1; i++) {
            if (nums[i + 1] - nums[i] > maxDiff) {
                idx.add(i);
            }
        }
        boolean[] ans = new boolean[queries.length];
        for (int i = 0; i < queries.length; i++) {
            int[] q = queries[i];
            ans[i] = binarySearch(idx, q[0]) == binarySearch(idx, q[1]);
        }
        return ans;
    }

    private int binarySearch(List<Integer> idx, int target) {
        int i = Collections.binarySearch(idx, target);
        return i < 0 ? ~i : i;
    }


}
