package leetcode.problems;

import java.util.*;

/*
3620. 恢复网络路径
给你一个包含 n 个节点（编号从 0 到 n - 1）的有向无环图。图由长度为 m 的二维数组 edges 表示，其中 edges[i] = [ui, vi, costi] 表示从节点 ui 到节点 vi 的单向通信，恢复成本为 costi。
一些节点可能处于离线状态。给定一个布尔数组 online，其中 online[i] = true 表示节点 i 在线。节点 0 和 n - 1 始终在线。
从 0 到 n - 1 的路径如果满足以下条件，那么它是 有效 的：
 路径上的所有中间节点都在线。
 路径上所有边的总恢复成本不超过 k。
对于每条有效路径，其 分数 定义为该路径上的最小边成本。
返回所有有效路径中的 最大 路径分数（即最大 最小 边成本）。如果没有有效路径，则返回 -1。
 */
class Solution3620 {
    public static void main(String[] args) {
        int[][] edges = new int[][]{{0, 1, 5}, {1, 3, 10}, {0, 2, 3}, {2, 3, 4}};
        boolean[] online = new boolean[]{true, true, true, true};
        long k = 10;
        new Solution3620().findMaxPathScore(edges, online, k);
    }

    public int findMaxPathScore(int[][] edges, boolean[] online, long k) {
        int n = online.length;
        List<int[]>[] g = new ArrayList[n];
        Arrays.setAll(g, _ -> new ArrayList<>());
        int[] deg = new int[n];
        int maxWt = -1;
        for (int[] e : edges) {
            int x = e[0];
            int y = e[1];
            int wt = e[2];
            if (online[x] && online[y]) {
                g[x].add(new int[]{y, wt});
                deg[y]++;
                if (x == 0) {
                    maxWt = Math.max(maxWt, wt);
                }
            }
        }

        // 先清理无法从 0 到达的边
        Queue<Integer> q = new ArrayDeque<>();
        for (int i = 1; i < n; i++) {
            if (deg[i] == 0) {
                q.offer(i);
            }
        }
        while (!q.isEmpty()) {
            int x = q.poll();
            for (int[] e : g[x]) {
                int y = e[0];
                if (--deg[y] == 0 && y > 0) {
                    q.offer(y);
                }
            }
        }

        long f[] = new long[n];
        int left = -1;
        int right = maxWt + 1;
        while (left + 1 < right) {
            int mid = left + (right - left) / 2;
            if (check(mid, g, deg.clone(), f, k)) {
                left = mid;
            } else {
                right = mid;
            }

        }
        return left;
    }

    private boolean check(int lower, List<int[]>[] g, int[] deg, long[] f, long k) {
        Arrays.fill(f, Long.MAX_VALUE / 2);
        // 除 2 防止加法溢出
        f[0] = 0;
        Queue<Integer> q = new ArrayDeque<>();
        q.offer(0);
        while (!q.isEmpty()) {
            int x = q.poll();
            if (x == g.length - 1) {
                return f[x] <= k;
            }
            for (int[] e : g[x]) {
                int y = e[0];
                int wt = e[1];
                if (wt >= lower) {
                    f[y] = Math.min(f[y], f[x] + wt);
                }
                if (--deg[y] == 0) {
                    q.offer(y);
                }
            }
        }
        // 无法到达 n-1
        return false;
    }


    public int findMaxPathScore1(int[][] edges, boolean[] online, long k) {
        int n = online.length;
        List<int[]>[] g = new ArrayList[n];
        Arrays.setAll(g, _ -> new ArrayList<>());
        int maxWt = -1;
        for (int[] e : edges) {
            int x = e[0];
            int y = e[1];
            int wt = e[2];
            if (online[x] && online[y]) {
                g[x].add(new int[]{y, wt});
                if (x == 0) {
                    maxWt = Math.max(maxWt, wt);
                }
            }
        }
        long[] memo = new long[n];
        int left = -1;
        int right = maxWt + 1;
        while (left + 1 < right) {
            int mid = left + (right - left) / 2;
            // -1 表示没有计算过
            Arrays.fill(memo, -1L);
            if (dfs(0, mid, g, memo) <= k) {
                left = mid;
            } else {
                right = mid;
            }
        }
        return left;
    }

    private long dfs(int x, int lower, List<int[]>[] g, long[] memo) {
        if (x == g.length - 1) {
            // 到达终点
            return 0;
        }
        if (memo[x] != -1) {
            // 之前计算过
            return memo[x];
        }
        long res = Long.MAX_VALUE / 2;
        // 防止加法溢出
        for (int[] e : g[x]) {
            int y = e[0];
            int wt = e[1];
            if (wt >= lower) {
                res = Math.min(res, dfs(y, lower, g, memo) + wt);
            }
        }
        // 记忆化
        return memo[x] = res;
    }
}
