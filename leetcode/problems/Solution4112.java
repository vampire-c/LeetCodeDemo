package leetcode.problems;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
4112. 将子树置零后的最大得分
给你一个长度为 n 的整数数组 parent，表示一棵节点编号从 0 到 n - 1 的有根树，其中 parent[i] 表示节点 i 的父节点。
树的根节点为节点 0，因此 parent[0] = -1。
另给你两个长度均为 n 的整数数组 op 和 score，其中 op[i] 决定节点 i 允许执行的操作，score[i] 表示该节点的分数。
你需要按照以下规则处理每个 非叶节点 i：
  如果 op[i] = 0，你可以选择节点 i 的 至多 一个子节点，并将以该子节点为根的 子树 中所有节点的分数设为 0。
  如果 op[i] = 1，你必须选择节点 i 的 恰好 一个子节点，并将以该子节点为根的子树中所有节点的分数设为 0。
每个非叶节点都必须恰好处理一次。你可以按任意顺序处理这些节点。
返回执行这些操作后，所有节点分数之和的 最大可能值。
叶节点 是没有子节点的节点。
以某个节点为根的 子树 由该节点及其所有后代节点组成。
 */
class Solution4112 {
    public static void main(String[] args) {
        int[] parent = new int[]{-1, 0, 0, 0, 1, 2, 3, 3};
        int[] op = new int[]{1, 1, 0, 0, 1, 1, 0, 1};
        int[] score = new int[]{5, 6, 1, 2, 3, 2, 3, -3};
        new Solution4112().maxScore(parent, op, score);
    }

    public int maxScore(int[] parent, int[] op, int[] score) {
        int n = parent.length;
        List<Integer>[] g = new ArrayList[n];
        Arrays.setAll(g, _ -> new ArrayList<>());
        for (int i = 1; i < n; i++) {
            g[parent[i]].add(i);
        }
        return dfs(0, g, op, score);
    }

    // 返回子树 x 的最大分数和
    private int dfs(int x, List<Integer>[] g, int[] op, int[] score) {
        int sum = score[x];
        if (g[x].isEmpty()) { // x 是叶子
            return sum;
        }
        int mn = Integer.MAX_VALUE;
        for (int y : g[x]) {
            int s = dfs(y, g, op, score); // 子树 y 的最大分数和
            sum += s; // 累加分数和
            mn = Math.min(mn, s); // 维护最小的分数和
        }
        if (mn < 0 || op[x] > 0) {
            sum -= mn; // 去掉最小的分数和
        }
        return sum;
    }
}
