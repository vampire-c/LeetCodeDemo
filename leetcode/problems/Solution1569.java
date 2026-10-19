package leetcode.problems;

/*
1569. 将子数组重新排序得到同一个二叉搜索树的方案数
给你一个数组 nums 表示 1 到 n 的一个排列。我们按照元素在 nums 中的顺序依次插入一个初始为空的二叉搜索树（BST）。请你统计将 nums 重新排序后，统计满足如下条件的方案数：重排后得到的二叉搜索树与 nums 原本数字顺序得到的二叉搜索树相同。
 比方说，给你 nums = [2,1,3]，我们得到一棵 2 为根，1 为左孩子，3 为右孩子的树。数组 [2,3,1] 也能得到相同的 BST，但 [3,2,1] 会得到一棵不同的 BST 。
请你返回重排 nums 后，与原数组 nums 得到相同二叉搜索树的方案数。
由于答案可能会很大，请将结果对 109 + 7 取余数。
 */
class Solution1569 {
    public static void main(String[] args) {
        int[] nums = new int[]{2, 1, 3};
        new Solution1569().numOfWays(nums);
    }

    private static final int MOD = 10_0000_0007;

    public int numOfWays(int[] nums) {
        // 0 和 n+1 作为哨兵节点
        int n = nums.length;
        int[] prev = new int[n + 2]; // 双向链表的前驱
        int[] next = new int[n + 2]; // 双向链表的后继
        int[] size = new int[n + 2]; // 子树大小(节点个数)
        for (int i = 0; i < n + 2; i++) {
            prev[i] = i - 1;
            next[i] = i + 1;
        }
        long fac = 1; // 分子
        long prod = 1; // 分母

        // 自底向上，计算每棵子树的大小
        for (int i = n - 1; i >= 0; i--) {
            fac = fac * (i + 1) % MOD;
            int x = nums[i];
            size[x] = 1;

            // x左右两侧最近的未被删除节点，即为x的左右儿子
            int left = prev[x];
            if (size[left] > 0) {
                // 加上左子树的大小
                size[x] += size[left];
                // 删除 left：在 left 的第一个节点与 x 之间建立双向链接
                int pl = prev[left];
                prev[x] = pl;
                next[pl] = x;
            }
            int right = next[x];
            if (size[right] > 0) {
                // 加上右子树的大小
                size[x] += size[right];
                // 删除 right：在 right 的下一个节点与 x 之间建立双向链接
                int nr = next[right];
                prev[nr] = x;
                next[x] = nr;
            }
            prod = prod * size[x] % MOD;
        }
        return (int) ((fac * pow(prod) - 1 + MOD) % MOD);
        // +MOD 保证结果非负
    }

    private long pow(long x) {
        long res = 1;
        for (int i = MOD - 2; i > 0; i /= 2) {
            if (i % 2 > 0) {
                res = res * x % MOD;
            }
            x = x * x % MOD;
        }
        return res;
    }
}
