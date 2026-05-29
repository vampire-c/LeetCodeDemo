package problems;

import entity.TreeNode;

/*
给你二叉树的根节点 root 和一个表示目标和的整数 targetSum 。
判断该树中是否存在 根节点到叶子节点 的路径，这条路径上所有节点值相加等于目标和 targetSum 。
如果存在，返回 true ；否则，返回 false 。
叶子节点 是指没有子节点的节点。
 */
class Solution0112 {

    static void main(String[] args) {

        new Solution0112().hasPathSum(
                new entity.TreeNode(5,
                        new TreeNode(4,
                                new TreeNode(11,
                                        new TreeNode(7),
                                        new TreeNode(2)
                                ),
                                null
                        ),
                        new entity.TreeNode(8,
                                new entity.TreeNode(13),
                                new TreeNode(4,
                                        null,
                                        new TreeNode(1)
                                )
                        )
                ),
                22
        );

        // new Solution0112().hasPathSum(
        //         new entity.TreeNode(1,
        //                 new entity.TreeNode(2),
        //                 new entity.TreeNode(3)
        //         ),
        //         4
        // );
    }

    public boolean hasPathSum(TreeNode root, int targetSum) {
        if (root == null) {
            return false;
        }
        targetSum = targetSum - root.val;
        if (root.left == null && root.right == null) {
            return targetSum == 0;
        }
        boolean bl = hasPathSum(root.left, targetSum);
        boolean br = hasPathSum(root.right, targetSum);
        return bl || br;
    }

}