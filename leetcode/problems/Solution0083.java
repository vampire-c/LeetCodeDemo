package leetcode.problems;

import leetcode.entity.ListNode;

/*
给定一个已排序的链表的头 head ， 删除所有重复的元素，使每个元素只出现一次 。返回 已排序的链表 。
 */
class Solution0083 {

    public static void main(String[] args) {
        new Solution0083().deleteDuplicates(new ListNode(1, new ListNode(1, new ListNode(2))));
    }

    public ListNode deleteDuplicates(ListNode head) {
        if (head == null) {
            return null;
        }
        ListNode cur = head;
        while (cur.next != null) {
            if (cur.next.val == cur.val) {
                cur.next = cur.next.next;
            } else {
                cur = cur.next;
            }
        }
        return head;
    }
}