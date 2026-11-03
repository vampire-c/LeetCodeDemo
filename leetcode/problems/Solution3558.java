package leetcode.problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
3558. 给边赋权值的方案数 I
给你一棵 n 个节点的无向树，节点从 1 到 n 编号，树以节点 1 为根。
树由一个长度为 n - 1 的二维整数数组 edges 表示，其中 edges[i] = [ui, vi] 表示在节点 ui 和 vi 之间有一条边。
一开始，所有边的权重为 0。你可以将每条边的权重设为 1 或 2。
两个节点 u 和 v 之间路径的 代价 是连接它们路径上所有边的权重之和。
选择任意一个 深度最大 的节点 x。返回从节点 1 到 x 的路径中，边权重之和为 奇数 的赋值方式数量。
由于答案可能很大，返回它对 109 + 7 取模的结果。
注意： 忽略从节点 1 到节点 x 的路径外的所有边。
 */
class Solution3558 {
    public static void main(String[] args) {
        int[][] edges = new int[][]{{1, 2}};
        new Solution3558().assignEdgeWeights(edges);
    }

    private final int MOD = 10_0000_0007;

    public int assignEdgeWeights(int[][] edges) {
        int n = edges.length + 1;
        List<Integer>[] g = new ArrayList[n + 1];
        Arrays.setAll(g, i -> new ArrayList<>());
        for (int[] e : edges) {
            int x = e[0];
            int y = e[1];
            g[x].add(y);
            g[y].add(x);
        }

        int k = dfs(1, 0, g);
        return (int) pow(2, k - 1);
    }

    private int dfs(int x, int fa, List<Integer>[] g) {
        int d = 0;
        for (int y : g[x]) {
            if (y != fa) {
                d = Math.max(d, dfs(y, x, g) + 1);
            }
        }
        return d;
    }

    private long pow(long x, int n) {
        long res = 1;
        for (; n > 0; n /= 2) {
            if (n % 2 > 0) {
                res = res * x % MOD;
            }
            x = x * x % MOD;
        }
        return res;
    }
}
