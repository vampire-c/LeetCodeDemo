package leetcode.problems;

import java.util.Arrays;

/*
3530. 有向无环图中合法拓扑排序的最大利润
给你一个由 n 个节点组成的有向无环图（DAG），节点编号从 0 到 n - 1，通过二维数组 edges 表示，其中 edges[i] = [ui, vi] 表示一条从节点 ui 指向节点 vi 的有向边。每个节点都有一个对应的 得分 ，由数组 score 给出，其中 score[i] 表示节点 i 的得分。
你需要以 有效的拓扑排序 顺序处理这些节点。每个节点在处理顺序中被分配一个编号从 1 开始的位置。
将每个节点的得分乘以其在拓扑排序中的位置，然后求和，得到的值称为 利润。
请返回在所有合法拓扑排序中可获得的 最大利润 。
拓扑排序 是一个对 DAG 中所有节点的线性排序，使得每条有向边 u → v 中，节点 u 都出现在 v 之前。
 */
class Solution3530 {
    public static void main(String[] args) {
        int n = 2;
        int[][] edges = new int[][]{{0, 1}};
        int[] score = new int[]{2, 3};
        new Solution3530().maxProfit(n, edges, score);
    }

    public int maxProfit1(int n, int[][] edges, int[] score) {
        if (edges.length == 0) {
            Arrays.sort(score);
            int ans = 0;
            for (int i = 0; i < n; i++) {
                ans += score[i] * (i + 1);
            }
            return ans;
        }

        // 记录每个节点的先修课(直接前驱)
        int[] pre = new int[n];
        for (int[] e : edges) {
            pre[e[1]] |= 1 << e[0];
        }

        int u = 1 << n;
        int[] f = new int[u];
        Arrays.fill(f, -1);
        f[0] = 0;

        for (int s = 0; s < u - 1; s++) {
            if (f[s] < 0) { // 不合法状态, 比如已经学完后面的课程, 但前面的课程还没学
                continue;
            }
            int i = Integer.bitCount(s); // 已学课程数
            // 枚举还没学过的课程 j, 且 j 的所有先修课都学完了
            for (int j = 0; j < n; j++) {
                if ((s >> j & 1) == 0 && (s | pre[j]) == s) {
                    int newS = s | 1 << j;
                    f[newS] = Math.max(f[newS], f[s] + score[j] * (i + 1));
                }
            }
        }
        return f[u - 1];
    }

    public int maxProfit2(int n, int[][] edges, int[] score) {
        if (edges.length == 0) {
            Arrays.sort(score);
            int ans = 0;
            for (int i = 0; i < n; i++) {
                ans += score[i] * (i + 1);
            }
            return ans;
        }

        // 记录每个节点的先修课(直接前驱)
        int[] pre = new int[n];
        for (int[] e : edges) {
            pre[e[1]] |= 1 << e[0];
        }

        int u = 1 << n;
        int[] f = new int[u];

        for (int s = u - 2; s >= 0; s--) {
            int i = Integer.bitCount(s); // 已学课程数
            // 枚举还没学过的课程 j,且 j 的所有先修课都学完了
            for (int j = 0; j < n; j++) {
                if ((s >> j & 1) == 0 && (s | pre[j]) == s) {
                    f[s] = Math.max(f[s], f[s | 1 << j] + score[j] * (i + 1));
                }
            }
        }
        return f[0];
    }

    public int maxProfit(int n, int[][] edges, int[] score) {
        if (edges.length == 0) {
            Arrays.sort(score);
            int ans = 0;
            for (int i = 0; i < n; i++) {
                ans += score[i] * (i + 1);
            }
            return ans;
        }

        // 记录每个节点的先修课(直接前驱)
        int[] pre = new int[n];
        for (int[] e : edges) {
            pre[e[1]] |= 1 << e[0];
        }

        int[] memo = new int[1 << n];
        return dfs(0, pre, score, memo);
    }

    private int dfs(int s, int[] pre, int[] score, int[] memo) {
        if (memo[s] > 0) { // 之前计算过
            return memo[s];
        }
        int res = 0;
        int i = Integer.bitCount(s); // 已学课程数
        // 枚举还没学过的课程 j, 且 j 的所有先修课都学完了
        for (int j = 0; j < pre.length; j++) {
            if ((s >> j & 1) == 0 && (s | pre[j]) == s) {
                res = Math.max(res, dfs(s | 1 << j, pre, score, memo) + score[j] * (i + 1));
            }
        }
        return memo[s] = res;
    }

}
