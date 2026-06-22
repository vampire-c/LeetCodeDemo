package problems;

/*
将两个升序链表合并为一个新的 升序 链表并返回。新链表是通过拼接给定的两个链表的所有节点组成的。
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