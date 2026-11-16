package leetcode.problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
4108. 使红色节点连通的最小代价
给你一个整数 n，表示一棵有 n 个节点的树，节点编号从 0 到 n - 1，并且树以节点 0 为 根节点。
这棵树由一个长度为 n - 1 的二维数组 edges 表示，其中 edges[i] = [ui, vi] 表示节点 ui 和 vi 之间存在一条 无向 边。
另给你一个长度为 n 的字符串 colors，其中 colors[i] 表示节点 i 的颜色：'R' 表示红色，'B' 表示蓝色。
你可以 翻转 任意节点的颜色：从 'R' 变为 'B'，或从 'B' 变为 'R'。翻转节点 u 的代价等于以节点 u 为根的子树的大小。
你的目标是通过翻转颜色，使所有 红色 节点在树中形成 一个连通分量 。蓝色节点可以不连通。没有红色节点的配置也视为有效。
返回实现这一目标所需的 最小总代价 。
 */
class Solution4108 {
    public static void main(String[] args) {
        int n = 3;
        String colors = "RBR";
        int[][] edges = new int[][]{{0, 1}, {1, 2}};
        new Solution4108().minCost(n, colors, edges);
    }

    private long base = 0;
    private long mx = 0;

    public long minCost(int n, String colors, int[][] edges) {
        List<Integer>[] g = new ArrayList[n];
        Arrays.setAll(g, _ -> new ArrayList<>());
        for (int[] e : edges) {
            int x = e[0];
            int y = e[1];
            g[x].add(y);
            g[y].add(x);
        }
        dfs(0, -1, g, colors.toCharArray());
        return base - mx;
    }

    private long[] dfs(int x, int fa, List<Integer>[] g, char[] colors) {
        int size = 1;
        long f = 0;
        // 遍历 x 的子树
        for (int y : g[x]) {
            if (y != fa) {
                long[] res = dfs(y, x, g, colors);
                size += res[0];
                // 如果 fy < 0,那么子树 y 都变成蓝色是最优的,这已经算入 base 中
                f += Math.max(res[1], 0);
            }
        }

        // 考虑节点 x
        if (colors[x] == 'R') {
            base += size; // 把 x 变成蓝色的代价
            f += size; // 把 x 恢复成红色可以让 base 减少
        } else {
            f -= size; // 把 x 变成红色会让base 增大 size
        }
        mx = Math.max(mx, f); // 最多可以让 base 减少多少
        return new long[]{size, f};
    }
}
