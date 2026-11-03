package leetcode.problems;

import leetcode.entity.TreeNode;

import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

/*
2196. 根据描述创建二叉树
给你一个二维整数数组 descriptions ，其中 descriptions[i] = [parenti, childi, isLefti]
表示 parenti 是 childi 在 二叉树 中的 父节点，二叉树中各节点的值 互不相同 。
此外：
 如果 isLefti == 1 ，那么 childi 就是 parenti 的左子节点。
 如果 isLefti == 0 ，那么 childi 就是 parenti 的右子节点。
请你根据 descriptions 的描述来构造二叉树并返回其 根节点 。
测试用例会保证可以构造出 有效 的二叉树。
 */
class Solution2196 {
    public static void main(String[] args) {
        int[][] descriptions = new int[][]{{20, 15, 1}, {20, 17, 0}, {50, 20, 1}, {50, 80, 0}, {80, 19, 1}};
        new Solution2196().createBinaryTree(descriptions);
    }

    public TreeNode createBinaryTree(int[][] descriptions) {
        Map<Integer, TreeNode> nodes = new HashMap<>(descriptions.length + 1, 1);
        int root = 0;

        for (int[] d : descriptions) {
            int x = d[0];
            int y = d[1];
            if (!nodes.containsKey(x)) {
                nodes.put(x, new TreeNode(x));
                root ^= x;
            }
            if (!nodes.containsKey(y)) {
                nodes.put(y, new TreeNode(y));
                root ^= y;
            }
            if (d[2] == 1) {
                nodes.get(x).left = nodes.get(y);
            } else {
                nodes.get(x).right = nodes.get(y);
            }
            root ^= y;
        }
        return nodes.get(root);
    }

    public TreeNode createBinaryTree1(int[][] descriptions) {
        int n = descriptions.length;
        Map<Integer, TreeNode> nodes = new HashMap<>(n + 1, 1);
        Set<Integer> children = new HashSet<>(n, 1);

        for (int[] d : descriptions) {
            int x = d[0];
            int y = d[1];
            nodes.computeIfAbsent(x, _ -> new TreeNode(x));
            nodes.computeIfAbsent(y, _ -> new TreeNode(y));
            if (d[2] == 1) {
                nodes.get(x).left = nodes.get(y);
            } else {
                nodes.get(x).right = nodes.get(y);
            }
            children.add(y);
        }

        for (Map.Entry<Integer, TreeNode> e : nodes.entrySet()) {
            if (!children.contains(e.getKey())) {
                return e.getValue();
            }
        }

        throw new IllegalArgumentException("descriptions is not a valid binary tree");
    }
}
