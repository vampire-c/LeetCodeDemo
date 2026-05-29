package problems;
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

import entity.Node;

import java.util.*;

/*
给定一个 N 叉树，找到其最大深度。
最大深度是指从根节点到最远叶子节点的最长路径上的节点总数。
N 叉树输入按层序遍历序列化表示，每组子节点由空值分隔（请参见示例）。
 */
class Solution0559 {

    static void main(String[] args) {

        List<entity.Node> nodes3 = new ArrayList<>();
        nodes3.add(new entity.Node(5));
        nodes3.add(new Node(6));
        entity.Node node3 = new entity.Node(3, nodes3);

        List<entity.Node> nodes1 = new ArrayList<>();
        nodes1.add(node3);
        nodes1.add(new entity.Node(2));
        nodes1.add(new Node(4));

        entity.Node node1 = new entity.Node(1, nodes1);

        new Solution0559().maxDepth(node1);
    }


    public int maxDepth(Node root) {
        if (root == null) {
            return 0;
        }
        int ans = 0;
        Deque<entity.Node> d = new ArrayDeque<>();
        d.addLast(root);
        while (!d.isEmpty()) {
            int size = d.size();
            while (size-- > 0) {
                entity.Node t = d.pollFirst();
                if (t != null && t.children != null) {
                    for (entity.Node node : t.children) {
                        d.addLast(node);
                    }
                }
            }
            ans++;
        }
        return ans;
    }

    public int maxDepth1(entity.Node root) {
        if (root == null) {
            return 0;
        }
        int ans = 0;
        if (root.children != null) {
            for (entity.Node node : root.children) {
                ans = Math.max(ans, maxDepth1(node));
            }
        }
        return ans + 1;
    }
}