package leetcode.problems;

import leetcode.entity.TreeNode;

/*
2236. 判断根结点是否等于子结点之和
给你一个 二叉树 的根结点 root，该二叉树由恰好 3 个结点组成：根结点、左子结点和右子结点。
如果根结点值等于两个子结点值之和，返回 true ，否则返回 false 。
 */
class Solution2236 {
    public static void main(String[] args) {
        TreeNode root = new TreeNode(1,
                new TreeNode(2), new TreeNode(3)
        );
        new Solution2236().checkTree(root);
    }

    // 扩展,
    public boolean checkTree1(TreeNode root) {
        if (root.left == null && root.right == null) {
            return true;
        }
        return root.val == root.left.val + root.right.val
                && checkTree1(root.left)
                && checkTree1(root.right);

    }

    public boolean checkTree(TreeNode root) {
        return root.val == root.left.val + root.right.val;
    }

}
