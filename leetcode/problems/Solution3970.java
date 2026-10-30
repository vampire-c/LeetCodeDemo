package leetcode.problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.PriorityQueue;

/*
3970. 最多 K 个连续相同字符的最短路径
给你一个整数 n，表示一个 有向加权 图中的节点数量，节点编号从 0 到 n - 1。
该图由二维数组 edges 表示，其中 edges[i] = [ui, vi, wi] 表示一条从节点 ui 指向节点 vi、权重为 wi 的有向边。
另给定一个长度为 n 的字符串 labels，其中 labels[i] 是分配给节点 i 的字符，以及一个整数 k。
返回一条从节点 0 到节点 n - 1 的路径的 最小总边权 ，并要求该路径上所有节点标签按顺序 拼接 后，
最多包含 k 个 连续相同 字符。如果不存在有效路径，返回 -1。
 */
class Solution3970 {
    public static void main(String[] args) {
        int n = 3;
        int[][] edges = new int[][]{{0, 1, 1}, {1, 2, 1}, {0, 2, 3}};
        String labels = "aab";
        int k = 1;
        new Solution3970().shortestPath(n, edges, labels, k);
    }

    public int shortestPath(int n, int[][] edges, String labels, int k) {
        char[] s = labels.toCharArray();
        List<int[]>[] g = new ArrayList[n];
        Arrays.setAll(g, _ -> new ArrayList<>());
        for (int[] e : edges) {
            g[e[0]].add(new int[]{e[1], e[2]});
        }

        int[][] dis = new int[n][k + 1];
        for (int[] row : dis) {
            Arrays.fill(row, Integer.MAX_VALUE);
        }

        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[0] - b[0]);
        pq.add(new int[]{0, 0, 1});

        while (!pq.isEmpty()) {
            int[] top = pq.poll();
            int d = top[0];
            int x = top[1];
            int cnt = top[2];
            if (x == n - 1) {
                return d;
            }
            if (d > dis[x][cnt]) {
                continue;
            }
            for (int[] e : g[x]) {
                int y = e[0];
                int newCnt = s[y] == s[x] ? cnt + 1 : 1;
                int newDis = d + e[1];
                if (newCnt <= k && newDis < dis[y][newCnt]) {
                    dis[y][newCnt] = newDis;
                    pq.add(new int[]{newDis, y, newCnt});
                }
            }
        }
        return -1;
    }
}
