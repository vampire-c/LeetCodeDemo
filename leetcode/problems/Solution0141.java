package problems;

import entity.ListNode;

import java.util.HashSet;
import java.util.Set;

/*
 * Definition for singly-linked list.
 * class entity.ListNode {
 *     int val;
 *     entity.ListNode next;
 *     entity.ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
给你一个链表的头节点 head ，判断链表中是否有环。
如果链表中有某个节点，可以通过连续跟踪 next 指针再次到达，则链表中存在环。
为了表示给定链表中的环，评测系统内部使用整数 pos 来表示链表尾连接到链表中的位置（索引从 0 开始）。
注意：pos 不作为参数进行传递 。仅仅是为了标识链表的实际情况。
如果链表中存在环 ，则返回 true 。 否则，返回 false 。
 */
public class Solution0141 {

    static void main(String[] args) {

        ListNode listNode1 = new ListNode(3);
        ListNode listNode2 = new ListNode(2);
        entity.ListNode listNode3 = new entity.ListNode(0);
        entity.ListNode listNode4 = new entity.ListNode(-4);

        listNode1.next = listNode2;
        listNode2.next = listNode3;
        listNode3.next = listNode4;
        listNode4.next = listNode2;

        new Solution0141().hasCycle(listNode1);
    }

    public boolean hasCycle(ListNode head) {
        entity.ListNode slow = head;
        ListNode fast = head;
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
            if (fast == slow) {
                return true;
            }
        }
        return false;
    }

    public boolean hasCycle1(ListNode head) {
        Set<ListNode> set = new HashSet<>();
        while (head != null) {
            if (!set.add(head)) {
                return true;
            }
            head = head.next;
        }
        return false;
    }
}