package problems;

import entity.TreeNode;

/*
给你一棵二叉树的根节点 root ，翻转这棵二叉树，并返回其根节点。
 */
class Solution0226 {

    static void main(String[] args) {
        entity.TreeNode treeNode =
                new entity.TreeNode(4,
                        new TreeNode(2,
                                new entity.TreeNode(1),
                                new entity.TreeNode(3)
                        ),
                        new TreeNode(7,
                                new entity.TreeNode(6),
                                new entity.TreeNode(9)
                        )
                );
        new Solution0226().invertTree(treeNode);
    }

    public entity.TreeNode invertTree(TreeNode root) {
        if (root == null) {
            return null;
        }
        entity.TreeNode temp = root.left;
        root.left = root.right;
        root.right = temp;
        invertTree(root.left);
        invertTree(root.right);
        return root;
    }

}