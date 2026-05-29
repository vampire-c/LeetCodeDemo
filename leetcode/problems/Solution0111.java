package problems;

import entity.TreeNode;

/*
给定一个二叉树，找出其最小深度。
最小深度是从根节点到最近叶子节点的最短路径上的节点数量。
说明：叶子节点是指没有子节点的节点。
 */
class Solution0111 {
    public static void main(String[] args) {
        new Solution0111().minDepth(
                new entity.TreeNode(3,
                        new entity.TreeNode(9),
                        new TreeNode(20,
                                new entity.TreeNode(15),
                                new entity.TreeNode(7)
                        )
                )
        );
    }

    int ans = Integer.MAX_VALUE;

    public int minDepth(entity.TreeNode root) {
        dfs(root, 0);
        return root == null ? 0 : ans;
    }

    private void dfs(entity.TreeNode node, int cnt) {
        if (node == null || ++cnt >= ans) {
            return;
        }
        if (node.left == null && node.right == null) {
            ans = cnt;
            return;
        }
        dfs(node.left, cnt);
        dfs(node.right, cnt);
    }


}