package leetcode.problems;

import leetcode.entity.ListNode;

/*
61. 旋转链表
给你一个链表的头节点 head ，旋转链表，将链表每个节点向右移动 k 个位置。
 */
class Solution0061 {
    public static void main(String[] args) {
        ListNode head =
                new ListNode(1,
                        new ListNode(2,
                                new ListNode(3,
                                        new ListNode(4,
                                                new ListNode(5
                                                )))));
        int k = 2;
        new Solution0061().rotateRight(head, k);
    }

    public ListNode rotateRight(ListNode head, int k) {
        if (head == null) {
            return null;
        }

        // 1.计算链表长度,并找到尾节点
        int length = 1;
        ListNode tail = head;
        while (tail.next != null) {
            length++;
            tail = tail.next;
        }
        k %= length;

        // 2.首尾相连
        tail.next = head;

        // 3.找倒数第 k+1 个节点,作为新链表的尾节点
        ListNode newTail = head;
        for (int i = 0; i < length - k - 1; i++) {
            newTail = newTail.next;
        }

        // 4.断开倒数第 k+1 个节点 (newTail) 和倒数第 k 个节点 (newHead)
        ListNode newHead = newTail.next;
        newTail.next = null;
        return newHead;
    }
}
