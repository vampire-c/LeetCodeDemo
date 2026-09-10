package leetcode.problems;

import leetcode.entity.TreeNode;

/*
给你一棵二叉树的根节点 root ，找出并返回满足要求的节点数，要求节点的值等于其 子树 中值的 平均值 。
注意：
n 个元素的平均值可以由 n 个元素 求和 然后再除以 n ，并 向下舍入 到最近的整数。
root 的 子树 由 root 和它的所有后代组成。
 */
class Solution2265 {
    public static void main(String[] args) {
        TreeNode root = new TreeNode(
                4,
                new TreeNode(8, new TreeNode(0), new TreeNode(1)),
                new TreeNode(5, null, new TreeNode(6))
        );
        new Solution2265().averageOfSubtree(root);
    }

    private int ans = 0;

    public int averageOfSubtree(TreeNode root) {
        dfs(root);
        return ans;
    }

    private int[] dfs(TreeNode node) {
        if (node == null) {
            return new int[]{0, 0};
        }
        int[] left = dfs(node.left);
        int[] right = dfs(node.right);
        int sum = left[0] + right[0] + node.val;
        int size = left[1] + right[1] + 1;
        if (node.val == sum / size) {
            ans++;
        }
        return new int[]{sum, size};
    }


}
