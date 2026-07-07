package leetcode.problems;


import leetcode.entity.TreeNode;

/*
给你一个二叉树的根节点 root ， 检查它是否轴对称。
 */
class Solution0101 {

    public static void main(String[] args) {
        new Solution0101().isSymmetric(
                new TreeNode(1,
                        new TreeNode(2, new TreeNode(3), new TreeNode(4)),
                        new TreeNode(2, new TreeNode(4), new TreeNode(3))
                )
        );
    }

    public boolean isSymmetric(TreeNode root) {
        return isSymmetricTree(root.left, root.right);
    }

    public boolean isSymmetricTree(TreeNode p, TreeNode q) {
        if (p == null || q == null) {
            return p == q;
        }
        return p.val == q.val && isSymmetricTree(p.left, q.right) && isSymmetricTree(p.right, q.left);
    }

}