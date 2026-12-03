package leetcode.problems;

import java.util.*;

/*
1203. 项目管理
有 n 个项目，每个项目或者不属于任何小组，或者属于 m 个小组之一。group[i] 表示第 i 个项目所属的小组，如果第 i 个项目不属于任何小组，则 group[i] 等于 -1。项目和小组都是从零开始编号的。可能存在小组不负责任何项目，即没有任何项目属于这个小组。
请你帮忙按要求安排这些项目的进度，并返回排序后的项目列表：
  同一小组的项目，排序后在列表中彼此相邻。
  项目之间存在一定的依赖关系，我们用一个列表 beforeItems 来表示，其中 beforeItems[i] 表示在进行第 i 个项目前（位于第 i 个项目左侧）应该完成的所有项目。
如果存在多个解决方案，只需要返回其中任意一个即可。如果没有合适的解决方案，就请返回一个 空列表 。
 */
class Solution1203 {
    public static void main(String[] args) {
        int n = 8;
        int m = 2;
        int[] group = new int[]{-1, -1, 1, 0, 0, 1, 0, -1};
        List<List<Integer>> beforeItems = new ArrayList<>(Arrays.asList(
                new ArrayList<Integer>(),
                new ArrayList<Integer>(Arrays.asList(6)),
                new ArrayList<Integer>(Arrays.asList(5)),
                new ArrayList<Integer>(Arrays.asList(6)),
                new ArrayList<Integer>(Arrays.asList(3, 6)),
                new ArrayList<Integer>(),
                new ArrayList<Integer>(),
                new ArrayList<Integer>()
        ));
        new Solution1203().sortItems(n, m, group, beforeItems);
    }

    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // groupItems[i] 保存组 i 的所有项目
        List<Integer>[] groupItems = new ArrayList[m + n];
        Arrays.setAll(groupItems, _ -> new ArrayList<>());
        for (int i = 0; i < n; i++) {
            int g = group[i];
            if (g < 0) { // 项目 i 不属于任何小组
                g = group[i] = m++; // 创建一个新的小组，方便拓扑排序
            }
            groupItems[g].add(i);
        }

        // 建图，顺带计算入度
        List<Integer>[] groupG = new ArrayList[m];
        Arrays.setAll(groupG, _ -> new ArrayList<>());
        int[] groupInDeg = new int[m];
        List<Integer>[] itemG = new ArrayList[n];
        Arrays.setAll(itemG, _ -> new ArrayList<>());
        int[] itemInDeg = new int[n];
        for (int x = 0; x < n; x++) {
            int gx = group[x];
            for (int y : beforeItems.get(x)) {
                int gy = group[y];
                if (gx != gy) {
                    groupG[gy].add(gx); // 组与组的依赖关系
                    groupInDeg[gx]++;
                } else {
                    itemG[y].add(x); // 同组项目的依赖关系
                    itemInDeg[x]++;
                }
            }
        }

        // 计算组与组之间的顺序
        List<Integer> groupIds = new ArrayList<>(m);
        for (int i = 0; i < m; i++) {
            groupIds.add(i);
        }
        int[] groupOrder = topologicalSort(groupG, groupInDeg, groupIds);
        if (groupOrder == null) { // 循环依赖
            return new int[0];
        }

        // 对每个组，计算组内的项目顺序
        int[] ans = new int[n];
        int size = 0;
        for (int i : groupOrder) {
            int[] itemOrder = topologicalSort(itemG, itemInDeg, groupItems[i]);
            if (itemOrder == null) { // 循环依赖
                return new int[0];
            }
            System.arraycopy(itemOrder, 0, ans, size, itemOrder.length);
            size += itemOrder.length;
        }
        return ans;
    }

    // 模板来源：https://leetcode.cn/discuss/post/3581143/
    // 返回有向图 g 的节点子集 subNodes 的拓扑序
    // 如果图中有环，返回空列表
    public int[] topologicalSort(List<Integer>[] g, int[] inDeg, List<Integer> subNodes) {
        Queue<Integer> q = new ArrayDeque<>();
        for (int x : subNodes) {
            if (inDeg[x] == 0) { // 节点 x 没有依赖，加入拓扑序
                q.offer(x);
            }
        }

        int[] topoOrder = new int[subNodes.size()];
        int size = 0;
        while (!q.isEmpty()) {
            int x = q.poll();
            topoOrder[size++] = x;
            // 节点 y 依赖节点 x
            for (int y : g[x]) {
                inDeg[y]--; // y 的依赖数量减一
                if (inDeg[y] == 0) { // y 的依赖都排在 y 的左边了，可以排 y
                    q.offer(y);
                }
            }
        }

        if (size < subNodes.size()) { // 图中有环
            return null;
        }
        return topoOrder;
    }

}
