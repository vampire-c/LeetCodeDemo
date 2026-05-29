package problems;

import entity.TreeNode;

/*
给你一个二叉树的根节点 root ， 检查它是否轴对称。
 */
class Solution0101 {

    public static void main(String[] args) {
        new Solution0101().isSymmetric(
                new entity.TreeNode(1,
                        new entity.TreeNode(2, new entity.TreeNode(3), new entity.TreeNode(4)),
                        new entity.TreeNode(2, new TreeNode(4), new entity.TreeNode(3))
                )
        );
    }

    public boolean isSymmetric(entity.TreeNode root) {
        return isSymmetricTree(root.left, root.right);
    }

    public boolean isSymmetricTree(TreeNode p, entity.TreeNode q) {
        if (p == null || q == null) {
            return p == q;
        }
        return p.val == q.val && isSymmetricTree(p.left, q.right) && isSymmetricTree(p.right, q.left);
    }

}