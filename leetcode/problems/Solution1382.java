package leetcode.problems;

import leetcode.entity.TreeNode;

import java.util.ArrayList;
import java.util.List;

/*
给你一棵二叉搜索树，请你返回一棵 平衡后 的二叉搜索树，新生成的树应该与原来的树有着相同的节点值。
如果有多种构造方法，请你返回任意一种。
如果一棵二叉搜索树中，每个节点的两棵子树高度差不超过 1 ，我们就称这棵二叉搜索树是 平衡的 。
 */
class Solution1382 {

    static void main(String[] args) {
        TreeNode treeNode =
                new TreeNode(1,
                        null,
                        new TreeNode(2,
                                null,
                                new TreeNode(3,
                                        null,
                                        new TreeNode(4)
                                )
                        )
                );

        TreeNode node = new Solution1382().balanceBST(treeNode);
        System.out.println(node);
    }

    public TreeNode balanceBST(TreeNode root) {
        List<Integer> list = inorder(root);
        return sortedArrayToBST(list);
    }

    public List<Integer> inorder(TreeNode root) {
        List<Integer> ans = new ArrayList<>();
        dfs(ans, root);
        return ans;
    }

    public void dfs(List<Integer> ans, TreeNode root) {
        if (root == null) {
            return;
        }
        dfs(ans, root.left);
        ans.add(root.val);
        dfs(ans, root.right);
    }

    public TreeNode sortedArrayToBST(List<Integer> list) {
        return buildBST(list, 0, list.size());
    }

    public TreeNode buildBST(List<Integer> list, int left, int right) {
        if (left == right) {
            return null;
        }
        int m = left + ((right - left) >> 1);
        Integer val = list.get(m);
        TreeNode leftNode = buildBST(list, left, m);
        TreeNode rightNode = buildBST(list, m + 1, right);
        return new TreeNode(val, leftNode, rightNode);
    }


}