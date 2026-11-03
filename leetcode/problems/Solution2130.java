package leetcode.problems;

import leetcode.entity.ListNode;

/*
2130. 链表最大孪生和
在一个大小为 n 且 n 为 偶数 的链表中，对于 0 <= i <= (n / 2) - 1 的 i ，第 i 个节点（下标从 0 开始）的孪生节点为第 (n-1-i) 个节点 。
比方说，n = 4 那么节点 0 是节点 3 的孪生节点，节点 1 是节点 2 的孪生节点。这是长度为 n = 4 的链表中所有的孪生节点。
孪生和 定义为一个节点和它孪生节点两者值之和。
给你一个长度为偶数的链表的头节点 head ，请你返回链表的 最大孪生和 。
 */
class Solution2130 {
    public static void main(String[] args) {
        ListNode head =
                new ListNode(5,
                        new ListNode(4,
                                new ListNode(2,
                                        new ListNode(1
                                        ))));
        new Solution2130().pairSum(head);
    }

    public int pairSum(ListNode head) {
        ListNode mid = middleNode(head);
        ListNode head2 = revereList(mid);

        int ans = 0;
        while (head2 != null) {
            ans = Math.max(ans, head.val + head2.val);
            head = head.next;
            head2 = head2.next;
        }
        return ans;
    }

    // 链表的中间结点
    private ListNode middleNode(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    // 反转链表
    private ListNode revereList(ListNode head) {
        ListNode pre = null;
        ListNode cur = head;
        while (cur != null) {
            ListNode nxt = cur.next;
            cur.next = pre;
            pre = cur;
            cur = nxt;
        }
        return pre;
    }


    private int ans;
    private ListNode left;

    public int pairSum1(ListNode head) {
        left = head;
        dfs(head);
        return ans;
    }

    private void dfs(ListNode right) {
        // 【递】 先把 right 移到链表末尾
        if (right.next != null) {
            dfs(right.next);
        }
        // 【归】 的过程就是在从右到左遍历链表
        ans = Math.max(ans, left.val + right.val);
        left = left.next; // left 往右走
        // 【归】 right 会往左走
    }


}
