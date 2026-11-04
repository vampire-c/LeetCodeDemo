package leetcode.problems;

/*
4099. 将锁定数组排序的最少操作次数
给你一个长度为 n 的整数数组 nums，其中 nums 是范围 [1, n] 内整数的一个 排列。
同时给你一个长度为 n 的 二进制 数组 locked 和一个整数 k。
 locked[i] = 1 表示下标 i 已锁定。
 locked[i] = 0 表示下标 i 已解锁。
你可以按 任意顺序 执行以下操作：
 交换：选择一个下标 i，需满足下标 i 和 i + 1 当前都处于解锁状态，然后交换 nums[i] 和 nums[i + 1]。
 解锁：选择一个下标 i，满足 locked[i] = 1，并通过将 locked[i] = 0 来 永久 解锁它。
你可以执行任意次数的交换操作，但 最多 只能执行 k 次解锁操作。
返回将 nums 排序为 严格递增 顺序所需的 最小总操作次数 。如果不可能，则返回 -1。
 */
class Solution4099 {
    public static void main(String[] args) {
        int[] nums = {2, 1, 3, 4};
        int[] locked = {0, 1, 0, 1};
        int k = 1;
        new Solution4099().minOperations(nums, locked, k);
    }


    public int minOperations(int[] nums, int[] locked, int k) {
        int n = nums.length;
        FenwickTree t = new FenwickTree(n);
        int ans = 0;
        for (int i = 0; i < n; ) {
            if (nums[i] == i + 1) { // nums[i] 已在正确位置上
                i++;
                continue;
            }
            int mx = -1;
            for (; i < n && mx != i; i++) {
                if (locked[i] > 0) {
                    if (k == 0) { // 无法解锁
                        return -1;
                    }
                    k--;
                    ans++;
                }
                int x = nums[i];
                ans += t.query(x, n); // x 与其左侧元素的逆序对个数
                t.update(x, 1);
                mx = Math.max(mx, x);
            }
        }
        return ans;
    }
}

class FenwickTree {
    private final int[] tree;

    public FenwickTree(int n) {
        tree = new int[n + 1]; // 使用下标 1 到 n
    }

    // a[i] 增加 val
    // 1 <= i <= n
    public void update(int i, int val) {
        for (; i < tree.length; i += i & -i) {
            tree[i] += val;
        }
    }

    // 求前缀和 a[1] + ... + a[i]
    // 1 <= i <= n
    public int pre(int i) {
        int res = 0;
        for (; i > 0; i &= i - 1) {
            res += tree[i];
        }
        return res;
    }

    // 求区间和 a[l] + ... + a[r]
    // 1 <= l <= r <= n
    public int query(int l, int r) {
        return pre(r) - pre(l - 1);
    }

}
