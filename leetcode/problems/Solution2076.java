package leetcode.problems;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

/*
2076. 处理含限制条件的好友请求
给你一个整数 n ，表示网络上的用户数目。每个用户按从 0 到 n - 1 进行编号。
给你一个下标从 0 开始的二维整数数组 restrictions ，其中 restrictions[i] = [xi, yi] 意味着用户 xi 和用户 yi 不能 成为 朋友 ，不管是 直接 还是通过其他用户 间接 。
最初，用户里没有人是其他用户的朋友。
给你一个下标从 0 开始的二维整数数组 requests 表示好友请求的列表，其中 requests[j] = [uj, vj] 是用户 uj 和用户 vj 之间的一条好友请求。
如果 uj 和 vj 可以成为 朋友 ，那么好友请求将会 成功 。每个好友请求都会按列表中给出的顺序进行处理（即，requests[j] 会在 requests[j + 1] 前）。
一旦请求成功，那么对所有未来的好友请求而言， uj 和 vj 将会 成为直接朋友 。
返回一个 布尔数组 result ，其中元素遵循此规则：如果第 j 个好友请求 成功 ，那么 result[j] 就是 true ；否则，为 false 。
注意：如果 uj 和 vj 已经是直接朋友，那么他们之间的请求将仍然 成功 。
 */
class Solution2076 {
    public static void main(String[] args) {
        int n = 3;
        int[][] restrictions = new int[][]{{0, 1}};
        int[][] requests = new int[][]{{0, 2}, {2, 1}};
        new Solution2076().friendRequests(n, restrictions, requests);
    }

    public boolean[] friendRequests(int n, int[][] restrictions, int[][] requests) {
        // 初始化并查集
        int[] fa = new int[n];
        Arrays.setAll(fa, i -> i);
        int[] size = new int[n];
        Arrays.fill(size, 1);

        // ban[i][x] 表示代表元为 i 的连通块不能代表元为 x 的连通块合并
        Set<Integer>[] ban = new HashSet[n];
        Arrays.setAll(ban, _ -> new HashSet<>());
        // 初始化无法合并的连通块
        for (int[] r : restrictions) {
            int x = r[0];
            int y = r[1];
            ban[x].add(y);
            ban[y].add(x);
        }

        boolean[] ans = new boolean[requests.length];
        for (int i = 0; i < requests.length; i++) {
            // 把代表元为 u 的连通块与代表元为 v 的连通块合并
            int u = find(requests[i][0], fa);
            int v = find(requests[i][1], fa);
            if (u == v) {
                ans[i] = true;
                continue;
            }
            if (ban[u].contains(v)) {
                continue;
            }

            // 启发式合并:总是把小的连通块合并到大的连通块
            if (size[u] > size[v]) {
                // 交换 u 和 v
                int tmp = u;
                u = v;
                v = tmp;
            }

            // 把 u 并入 v, 那么无法与 u 合并的连通块, 也无法与 v 合并
            for (int x : ban[u]) {
                ban[v].add(x);
                ban[x].remove(u); // 删掉旧的
                ban[x].add(v); // 添加新的
            }
            ban[u] = null; // 保证空间复杂度

            fa[u] = v; // 并查集合并
            size[v] += size[u];
            ans[i] = true;
        }
        return ans;
    }

    public boolean[] friendRequests1(int n, int[][] restrictions, int[][] requests) {
        // 初始化并查集
        int[] fa = new int[n];
        Arrays.setAll(fa, i -> i); // fa[i]=i

        boolean[] ans = new boolean[requests.length];
        next:
        for (int i = 0; i < requests.length; i++) {
            int u = find(requests[i][0], fa);
            int v = find(requests[i][1], fa);
            // 暴力检查
            boolean ok = true;
            for (int[] r : restrictions) {
                int x = find(r[0], fa);
                int y = find(r[1], fa);
                if (x == u && y == v || x == v && y == u) {
                    ok = false;
                    continue next; // 不能连边
                }
            }
            // 可以连边
            fa[u] = v; // 并查集合并
            ans[i] = true;
        }
        return ans;
    }

    private int find(int x, int[] fa) {
        if (fa[x] != x) {
            fa[x] = find(fa[x], fa);
        }
        return fa[x];
    }

}
