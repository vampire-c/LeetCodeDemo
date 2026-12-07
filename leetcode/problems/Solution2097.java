package leetcode.problems;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/*
2097. 合法重新排列数对
给你一个下标从 0 开始的二维整数数组 pairs ，其中 pairs[i] = [starti, endi] 。
如果 pairs 的一个重新排列，满足对每一个下标 i （ 1 <= i < pairs.length ）都有 endi-1 == starti ，
那么我们就认为这个重新排列是 pairs 的一个 合法重新排列 。
请你返回 任意一个 pairs 的合法重新排列。
注意：数据保证至少存在一个 pairs 的合法重新排列。
 */
class Solution2097 {
    public static void main(String[] args) {
        int[][] pairs = new int[][]{{5, 1}, {4, 5}, {11, 9}, {9, 4}};
        new Solution2097().validArrangement(pairs);
    }

    private int[][] ans;
    private int size = 0;

    public int[][] validArrangement(int[][] pairs) {
        Map<Integer, List<int[]>> g = new HashMap<>();
        Map<Integer, Integer> inDeg = new HashMap<>();
        for (int i = 0; i < pairs.length; i++) {
            int x = pairs[i][0];
            int y = pairs[i][1];
            g.computeIfAbsent(x, _ -> new ArrayList<>()).add(new int[]{y, i});
            inDeg.merge(y, 1, Integer::sum);
        }

        int start = 0;
        for (Map.Entry<Integer, List<int[]>> e : g.entrySet()) {
            int i = e.getKey();
            List<int[]> to = e.getValue();
            if (to.size() == inDeg.getOrDefault(i, 0) + 1) {
                start = i;
                break;
            }
            start = i;
        }

        ans = new int[pairs.length][];
        dfs(start, g, pairs);
        reverse(ans);
        return ans;
    }


    private void dfs(int x, Map<Integer, List<int[]>> g, int[][] pairs) {
        List<int[]> to = g.get(x);
        while (to != null && !to.isEmpty()) {
            int[] edge = to.removeLast();
            int y = edge[0];
            int i = edge[1];
            dfs(y, g, pairs);
            ans[size++] = pairs[i];
        }
    }

    private void reverse(int[][] ints) {
        for (int i = 0, j = ints.length - 1; i < j; i++, j--) {
            int[] tmp = ints[i];
            ints[i] = ints[j];
            ints[j] = tmp;
        }
    }

}
