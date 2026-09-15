package leetcode.problems;

import leetcode.entity.ListNode;

/*
给你一个链表的头节点 head 。删除 链表的 中间节点 ，并返回修改后的链表的头节点 head 。
长度为 n 链表的中间节点是从头数起第 ⌊n / 2⌋ 个节点（下标从 0 开始），其中 ⌊x⌋ 表示小于或等于 x 的最大整数。
对于 n = 1、2、3、4 和 5 的情况，中间节点的下标分别是 0、1、1、2 和 2 。
 */
class Solution2095 {
    public static void main(String[] args) {
        ListNode head =
                new ListNode(1,
                        new ListNode(3,
                                new ListNode(4,
                                        new ListNode(7,
                                                new ListNode(1,
                                                        new ListNode(2,
                                                                new ListNode(6
                                                                )))))));
        new Solution2095().deleteMiddle(head);
    }

    public ListNode deleteMiddle(ListNode head) {
        ListNode dummy = new ListNode(0, head);
        ListNode slow = dummy;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        slow.next = slow.next.next;
        // 删除slow的下一个节点
        return dummy.next;
    }

    public ListNode deleteMiddle1(ListNode head) {
        if (head.next == null) {
            // 只有一个节点
            return null;
        }
        ListNode slow = head;
        ListNode fast = head.next.next;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        slow.next = slow.next.next;
        // 删除slow的下一个节点
        return head;
    }
}
