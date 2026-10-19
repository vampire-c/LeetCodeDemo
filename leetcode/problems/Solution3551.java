package leetcode.problems;

import java.util.Arrays;

class Solution3551 {
    public static void main(String[] args) {
        int[] nums = new int[]{22, 14, 33, 7};
        new Solution3551().minSwaps(nums);
    }

    public int minSwaps(int[] nums) {
        int n = nums.length;
        int[][] ints = new int[n][3];
        for (int i = 0; i < n; i++) {
            int s = 0;
            for (int x = nums[i]; x > 0; x /= 10) {
                s += x % 10;
            }
            ints[i][0] = s;
            ints[i][1] = nums[i];
            ints[i][2] = i;
        }
        Arrays.sort(ints, (p, q) -> p[0] != q[0] ? p[0] - q[0] : p[1] - q[1]);
        int cc = 0;
        for (int[] t : ints) {
            int i = t[2];
            if (i < 0) {
                continue;
            }
            cc++;
            while (i >= 0) {
                int nxt = ints[i][2];
                ints[i][2] = -1;
                i = nxt;
            }
        }
        return n - cc;
    }

    public int minSwaps1(int[] nums) {
        int n = nums.length;
        int[][] ints = new int[n][3];
        for (int i = 0; i < n; i++) {
            int s = 0;
            for (int x = nums[i]; x > 0; x /= 10) {
                s += x % 10;
            }
            ints[i][0] = s;
            ints[i][1] = nums[i];
            ints[i][2] = i;
        }

        Arrays.sort(ints, (p, q) -> p[0] != q[0] ? p[0] - q[0] : p[1] - q[1]);
        UnionFind u = new UnionFind(n);
        for (int i = 0; i < n; i++) {
            u.merge(i, ints[i][2]);
        }
        return n - u.cc;
    }


}

// 完整的并查集模板
class UnionFind {
    private final int[] fa; // 代表元
    public int cc; // 连通块个数

    UnionFind(int n) {
        // 一开始有 n 个几个 {0},{1},...,{n-1}
        // 集合 i 的代表元是自己，大小为 1
        fa = new int[n];
        for (int i = 0; i < n; i++) {
            fa[i] = i;
        }
        cc = n;
    }

    // 返回 x 所在集合的代表元
    // 同时做路径压缩，也就是吧 x 所在集合中的所有元素的 fa 都改成代表元
    public int find(int x) {
        // 如果 fa[x] == x，则代表 x 是代表元
        if (fa[x] != x) {
            fa[x] = find(fa[x]); // fa 改成代表元
        }
        return fa[x];
    }

    // 把 from 所在集合合并到 to 所在集合中
    public void merge(int from, int to) {
        int x = find(from);
        int y = find(to);
        if (x == y) { // from 和 to 在同一个集合中，不做合并
            return;
        }
        fa[x] = y; // 合并集合。修改后就可以认为from和同在同一个集合
        cc--; // 成功合并，连通块个数减一
    }

}