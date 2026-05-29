package problems;

import entity.TreeNode;

/*
给你两棵二叉树的根节点 p 和 q ，编写一个函数来检验这两棵树是否相同。
如果两个树在结构上相同，并且节点具有相同的值，则认为它们是相同的。
 */
class Solution0100 {

    static void main(String[] args) {
        entity.TreeNode treeNode1 =
                new TreeNode(
                        1,
                        new TreeNode(2),
                        new TreeNode(3)
                );
        entity.TreeNode treeNode2 =
                new entity.TreeNode(
                        1,
                        new TreeNode(2),
                        new TreeNode(3)
                );
        new Solution0100().isSameTree(treeNode1, treeNode2);
    }

    public boolean isSameTree(entity.TreeNode p, entity.TreeNode q) {
        if (p == null || q == null) {
            return p == q;
        }
        boolean val = p.val == q.val;
        boolean left = isSameTree(p.left, q.left);
        boolean right = isSameTree(p.right, q.right);
        return val && left && right;
    }
}