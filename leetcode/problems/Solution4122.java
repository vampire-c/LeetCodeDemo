package leetcode.problems;

import java.util.*;

/*
4122. 信号激活的最早时刻
给你一个整数 n 和一张包含 n 个节点的 有向 图，节点编号从 0 到 n - 1。
该图用二维数组 edges 表示，其中 edges[i] = [ui, vi, delayi] 表示一条从节点 ui 指向节点 vi 的边，信号沿这条边传播需要 delayi 个时间单位。
如果存在一条从节点 u 指向节点 v 的边，则称节点 u 是节点 v 的一个 入邻居。
节点 0 在时刻 0 处于 激活 状态，其余节点初始时均未激活。
当一个节点在时刻 t 激活时，它会 立即 沿每条 出边 各发送一个信号。
节点一旦激活，就会保持激活状态，不会再次发送这些信号。沿一条延迟为 d 的边发送的信号会在时刻 t + d 到达。
另给你一个长度为 n 的整数数组 requiredSignals，其中 requiredSignals[i] 表示节点 i 在激活之前 必须 从多少个 不同的入邻居 收到信号。
对于尚未激活的节点 i，它会在收到来自 至少 requiredSignals[i] 个 不同的入邻居 的信号的 最早 时刻 t 激活。
返回一个长度为 n 的数组 ans，其中 ans[i] 是节点 i 激活的 最早 时刻。如果节点 i 永远不会 激活，则 ans[i] 应为 -1。
注意： requiredSignals[0] 的值不影响结果，因为节点 0 在时刻 0 就已激活，并在该时刻沿出边发送信号。
 */
class Solution4122 {
    public static void main(String[] args) {
        int n = 3;
        int[][] edges = new int[][]{{0, 1, 1}, {0, 2, 1}};
        int[] requiredSignals = new int[]{1, 1, 2};
        new Solution4122().earliestActivationTimes(n, edges, requiredSignals);
    }

    public long[] earliestActivationTimes(int n, int[][] edges, int[] requiredSignals) {
        List<int[]>[] g = new ArrayList[n];
        Arrays.setAll(g, _ -> new ArrayList<>());
        for (int[] e : edges) {
            g[e[0]].add(new int[]{e[1], e[2]});
        }
        long[] ans = new long[n];
        Arrays.fill(ans, -1);
        PriorityQueue<long[]> pq = new PriorityQueue<>(Comparator.comparingLong(p -> p[0]));
        pq.offer(new long[]{0, 0});
        requiredSignals[0] = 1;

        while (!pq.isEmpty()) {
            long[] top = pq.poll();
            long t = top[0];
            int x = (int) top[1];
            requiredSignals[x]--;
            if (requiredSignals[x] != 0) {
                continue;
            }
            ans[x] = t;
            for (int[] e : g[x]) {
                pq.offer(new long[]{t + e[1], e[0]});
            }
        }
        return ans;
    }
}
