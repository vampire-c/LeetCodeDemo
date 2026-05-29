package problems;

import entity.TreeNode;

/*
给你一个整数数组 nums ，其中元素已经按 升序 排列，请你将其转换为一棵 平衡 二叉搜索树。
 */
class Solution0108 {

    public static void main(String[] args) {
        new Solution0108().sortedArrayToBST(new int[]{-10, -3, 0, 5, 9});
    }

    public TreeNode sortedArrayToBST(int[] nums) {
        TreeNode dfs = dfs(nums, 0, nums.length);
        return dfs;
    }

    private entity.TreeNode dfs(int[] nums, int left, int right) {
        if (left == right) {
            return null;
        }
        int m = (left + right) >>> 1;
        TreeNode dfs1 = dfs(nums, left, m);
        entity.TreeNode dfs2 = dfs(nums, m + 1, right);
        int num = nums[m];
        return new entity.TreeNode(num, dfs1, dfs2);
    }
}