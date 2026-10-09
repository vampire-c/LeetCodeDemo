package leetcode.problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
2492. 两个城市间路径的最小分数
给你一个正整数 n ，表示总共有 n 个城市，城市从 1 到 n 编号。给你一个二维数组 roads ，其中 roads[i] = [ai, bi, distancei] 表示城市 ai 和 bi 之间有一条 双向 道路，道路距离为 distancei 。城市构成的图不一定是连通的。
两个城市之间一条路径的 分数 定义为这条路径中道路的 最小 距离。
返回城市 1 和城市 n 之间的所有路径的 最小 分数。
注意：
一条路径指的是两个城市之间的道路序列。
一条路径可以 多次 包含同一条道路，你也可以沿着路径多次到达城市 1 和城市 n 。
测试数据保证城市 1 和城市n 之间 至少 有一条路径。
 */
class Solution2492 {
    public static void main(String[] args) {
        int n = 4;
        int[][] roads = new int[][]{
                {1, 2, 9},
                {2, 3, 6},
                {2, 4, 5},
                {1, 4, 7},
        };
        new Solution2492().minScore(n, roads);
    }

    private int ans = Integer.MAX_VALUE;

    public int minScore(int n, int[][] roads) {
        List<int[]>[] g = new ArrayList[n + 1];
        Arrays.setAll(g, _ -> new ArrayList<>());
        for (int[] e : roads) {
            int x = e[0];
            int y = e[1];
            int dis = e[2];
            g[x].add(new int[]{y, dis});
            g[y].add(new int[]{x, dis});
        }
        boolean[] vis = new boolean[n + 1];
        // 避免节点 1 所在连通块
        dfs(1, g, vis);
        return ans;
    }

    private void dfs(int x, List<int[]>[] g, boolean[] vis) {
        vis[x] = true; // 避免重复访问
        for (int[] e : g[x]) {
            ans = Math.min(ans, e[1]);
            if (!vis[e[0]]) {
                dfs(e[0], g, vis);
            }
        }
    }


}
