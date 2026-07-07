package leetcode.problems;

import leetcode.entity.ListNode;

/*
 * Definition for singly-linked list.
 * public class entity.ListNode {
 *     int val;
 *     entity.ListNode next;
 *     entity.ListNode() {}
 *     entity.ListNode(int val) { this.val = val; }
 *     entity.ListNode(int val, entity.ListNode next) { this.val = val; this.next = next; }
 * }
给你单链表的头节点 head ，请你反转链表，并返回反转后的链表。
 */
class Solution0206 {

    static void main(String[] args) {

        ListNode listNode =
                new ListNode(1,
                        new ListNode(2,
                                new ListNode(3,
                                        new ListNode(4,
                                                new ListNode(5
                                                )))));


        ListNode listNode1 = new Solution0206().reverseList(listNode);
        System.out.println(listNode1);

    }


    public ListNode reverseList(ListNode head) {
        ListNode pre = null;
        while (head != null) {
            ListNode next = head.next;
            head.next = pre;
            pre = head;
            head = next;
        }
        return pre;
    }

    public ListNode reverseList1(ListNode head) {
        ListNode temp = null;
        while (head != null) {
            temp = new ListNode(head.val, temp);
            head = head.next;
        }
        return temp;
    }

}
/*

head    1,2,3,4,5
cur     1,2,3,4,5
pre     null

next    2,3,4,5
pre     1
cur     2,3,4,5

next    3,4,5
pre     2,1
cur     3,4,5

next    4,5
pre     3,2,1
cur     4,5

next    5
pre     4,3,2,1
cur     5

next    null
pre     5,4,3,2,1
cur     null


pre     5,4,3,2,1

 */