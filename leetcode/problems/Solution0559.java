package leetcode.problems;

import leetcode.entity.Node;

import java.util.*;

/*
// Definition for a entity.Node.
class entity.Node {
    public int val;
    public List<entity.Node> children;

    public entity.Node() {}

    public entity.Node(int _val) {
        val = _val;
    }

    public entity.Node(int _val, List<entity.Node> _children) {
        val = _val;
        children = _children;
    }
};
*/

/*
给定一个 N 叉树，找到其最大深度。
最大深度是指从根节点到最远叶子节点的最长路径上的节点总数。
N 叉树输入按层序遍历序列化表示，每组子节点由空值分隔（请参见示例）。
 */
class Solution0559 {

    static void main(String[] args) {

        List<Node> nodes3 = new ArrayList<>();
        nodes3.add(new Node(5));
        nodes3.add(new Node(6));
        Node node3 = new Node(3, nodes3);

        List<Node> nodes1 = new ArrayList<>();
        nodes1.add(node3);
        nodes1.add(new Node(2));
        nodes1.add(new Node(4));

        Node node1 = new Node(1, nodes1);

        new Solution0559().maxDepth(node1);
    }


    public int maxDepth(Node root) {
        if (root == null) {
            return 0;
        }
        int ans = 0;
        Deque<Node> d = new ArrayDeque<>();
        d.addLast(root);
        while (!d.isEmpty()) {
            int size = d.size();
            while (size-- > 0) {
                Node t = d.pollFirst();
                if (t != null && t.children != null) {
                    for (Node node : t.children) {
                        d.addLast(node);
                    }
                }
            }
            ans++;
        }
        return ans;
    }

    public int maxDepth1(Node root) {
        if (root == null) {
            return 0;
        }
        int ans = 0;
        if (root.children != null) {
            for (Node node : root.children) {
                ans = Math.max(ans, maxDepth1(node));
            }
        }
        return ans + 1;
    }
}