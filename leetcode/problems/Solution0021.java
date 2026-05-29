package problems;

/*
 * Definition for singly-linked list.
 * public class entity.ListNode {
 *     int val;
 *     entity.ListNode next;
 *     entity.ListNode() {}
 *     entity.ListNode(int val) { this.val = val; }
 *     entity.ListNode(int val, entity.ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution0021 {

    public static void main(String[] args) {
        new Solution0021().mergeTwoLists(
                new entity.ListNode(1,
                        new entity.ListNode(2,
                                new entity.ListNode(4))),
                new entity.ListNode(1,
                        new entity.ListNode(3,
                                new entity.ListNode(4)))
        );


    }

    public entity.ListNode mergeTwoLists(entity.ListNode list1, entity.ListNode list2) {
        if (list1 == null) {
            return list2;
        } else if (list2 == null) {
            return list1;
        } else if (list1.val < list2.val) {
            return new entity.ListNode(list1.val, mergeTwoLists(list1.next, list2));
        } else {
            return new entity.ListNode(list2.val, mergeTwoLists(list1, list2.next));
        }
    }
}