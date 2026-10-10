package leetcode.problems;

/*
3525. 求出数组的 X 值 II
给你一个由 正整数 组成的数组 nums 和一个 正整数 k。同时给你一个二维数组 queries，其中 queries[i] = [indexi, valuei, starti, xi]。
你可以对 nums 执行 一次 操作，移除 nums 的任意 后缀 ，使得 nums 仍然非空。
给定一个 x，nums 的 x值 定义为执行以上操作后剩余元素的 乘积 除以 k 的 余数 为 x 的方案数。
对于 queries 中的每个查询，你需要执行以下操作，然后确定 xi 对应的 nums 的 x值：
 将 nums[indexi] 更新为 valuei。仅这个更改在接下来的所有查询中保留。
 移除 前缀 nums[0..(starti - 1)]（nums[0..(-1)] 表示 空前缀 ）。
返回一个长度为 queries.length 的数组 result，其中 result[i] 是第 i 个查询的答案。
数组的一个 前缀 是从数组开始位置到任意位置的子数组。
数组的一个 后缀 是从数组中任意位置开始直到结束的子数组。
子数组 是数组中一段连续的元素序列。
注意：操作中所选的前缀或后缀可以是 空的 。
注意：x值在本题中与问题 I 有不同的定义。
 */
class Solution3525 {
    public static void main(String[] args) {
        int[] nums = new int[]{1, 2, 3, 4, 5};
        int k = 3;
        int[][] queries = new int[][]{
                {2, 2, 0, 2},
                {3, 3, 3, 0},
                {0, 1, 0, 1},
        };
        new Solution3525().resultArray(nums, k, queries);
    }


    public int[] resultArray(int[] nums, int k, int[][] queries) {
        SegmentTree t = new SegmentTree(nums, k);
        int n = nums.length;
        int[] ans = new int[queries.length];
        for (int qi = 0; qi < queries.length; qi++) {
            int[] q = queries[qi];
            t.update(q[0], q[1]);
            ans[qi] = t.query(q[2], n - 1, q[3]);
        }
        return ans;
    }
}


class SegmentTree {

    private record Data(int mul, int[] cnt) {
    }

    private final int k;
    private final int n;
    private final Data[] tree;

    // 合并两个 Data
    private Data mergeData(Data a, Data b) {
        int[] cnt = a.cnt.clone();
        for (int i = 0; i < k; i++) {
            cnt[a.mul * i % k] += b.cnt[i];
        }
        return new Data(a.mul * b.mul % k, cnt);
    }

    private Data newData(int val) {
        int mul = val % k;
        int[] cnt = new int[k];
        cnt[mul] = 1;
        return new Data(mul, cnt);
    }

    // 线段树维护数组 a
    public SegmentTree(int[] a, int k) {
        this.k = k;
        n = a.length;
        tree = new Data[2 << (32 - Integer.numberOfLeadingZeros(n - 1))];
        build(a, 1, 0, n - 1);
    }

    // 更新 a[i] 为 newData(val)
    // 时间复杂度 O(log n)
    public void update(int i, int val) {
        update(1, 0, n - 1, i, val);
    }

    // 返回用 mergeData 合并所有 a[i] 的计算结果，其中 i 在闭区间 [ql, qr] 中
    // 时间复杂度 O(log n)
    public int query(int ql, int qr, int x) {
        return query(1, 0, n - 1, ql, qr).cnt[x];
    }

    // 合并左右儿子的 Data 到当前节点
    private void maintain(int node) {
        tree[node] = mergeData(tree[node * 2], tree[node * 2 + 1]);
    }

    // 用 a 初始化线段树
    // 时间复杂度 O(n)
    private void build(int[] a, int node, int l, int r) {
        if (l == r) { // 叶子
            tree[node] = newData(a[l]); // 初始化叶节点的值
            return;
        }
        int m = (l + r) / 2;
        build(a, node * 2, l, m); // 初始化左子树
        build(a, node * 2 + 1, m + 1, r); // 初始化右子树
        maintain(node);
    }

    private void update(int node, int l, int r, int i, int val) {
        if (l == r) { // 叶子（到达目标）
            tree[node] = newData(val);
            return;
        }
        int m = (l + r) / 2;
        if (i <= m) { // i 在左子树
            update(node * 2, l, m, i, val);
        } else { // i 在右子树
            update(node * 2 + 1, m + 1, r, i, val);
        }
        maintain(node);
    }

    private Data query(int node, int l, int r, int ql, int qr) {
        if (ql <= l && r <= qr) { // 当前子树完全在 [ql, qr] 内
            return tree[node];
        }
        int m = (l + r) / 2;
        if (qr <= m) { // [ql, qr] 在左子树
            return query(node * 2, l, m, ql, qr);
        }
        if (ql > m) { // [ql, qr] 在右子树
            return query(node * 2 + 1, m + 1, r, ql, qr);
        }
        Data lRes = query(node * 2, l, m, ql, qr);
        Data rRes = query(node * 2 + 1, m + 1, r, ql, qr);
        return mergeData(lRes, rRes);
    }

}
