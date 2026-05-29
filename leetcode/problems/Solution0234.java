package problems;

import entity.ListNode;

/*
 * Definition for singly-linked list.
 * public class entity.ListNode {
 *     int val;
 *     entity.ListNode next;
 *     entity.ListNode() {}
 *     entity.ListNode(int val) { this.val = val; }
 *     entity.ListNode(int val, entity.ListNode next) { this.val = val; this.next = next; }
 * }
给你一个单链表的头节点 head ，请你判断该链表是否为回文链表。如果是，返回 true ；否则，返回 false 。
 */
class Solution0234 {

    static void main(String[] args) {

        entity.ListNode listNode =
                new entity.ListNode(1,
                        new ListNode(2,
                                new ListNode(2,
                                        new entity.ListNode(1
                                        ))));

        new Solution0234().isPalindrome(listNode);
    }

    public boolean isPalindrome(entity.ListNode head) {
        entity.ListNode mid = middleNode(head);
        ListNode reverse = reverseList(mid);
        while (reverse != null) {
            if (head.val != reverse.val) {
                return false;
            }
            head = head.next;
            reverse = reverse.next;
        }
        return true;
    }


    public ListNode middleNode(entity.ListNode head) {
        entity.ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    public ListNode reverseList(entity.ListNode head) {
        entity.ListNode pre = null;
        while (head != null) {
            ListNode next = head.next;
            head.next = pre;
            pre = head;
            head = next;
        }
        return pre;
    }

}