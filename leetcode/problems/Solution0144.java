package problems;

import entity.TreeNode;

import java.util.ArrayList;
import java.util.List;

/*
给你二叉树的根节点 root ，返回它节点值的 前序 遍历。
 */
class Solution0144 {

    static void main(String[] args) {
        List<Integer> integers = new Solution0144().preorderTraversal(
                new entity.TreeNode(1,
                        null,
                        new TreeNode(2,
                                new TreeNode(3),
                                null
                        )
                )
        );

        List<Integer> integers1 = new Solution0144().preorderTraversal(
                new entity.TreeNode(1,
                        new TreeNode(2,
                                new TreeNode(4),
                                new TreeNode(5,
                                        new entity.TreeNode(6),
                                        new entity.TreeNode(7)
                                )
                        ),
                        new entity.TreeNode(3,
                                null,
                                new TreeNode(8,
                                        new TreeNode(9),
                                        null
                                )
                        )
                )
        );
        // System.out.println(integers);
        System.out.println(integers1);


    }

    List<Integer> ans = new ArrayList<>();

    public List<Integer> preorderTraversal(TreeNode root) {
        if (root != null) {
            ans.add(root.val);
            preorderTraversal(root.left);
            preorderTraversal(root.right);
        }
        return ans;
    }
}