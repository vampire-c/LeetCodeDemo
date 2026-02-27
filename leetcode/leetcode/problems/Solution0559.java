package leetcode.problems;
/*
// Definition for a Node.
class Node {
    public int val;
    public List<Node> children;

    public Node() {}

    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, List<Node> _children) {
        val = _val;
        children = _children;
    }
};
*/

import leetcode.Node;

import java.util.*;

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