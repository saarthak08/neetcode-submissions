/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        if (list1 == null && list2 == null) {
            return null;
        }
        ListNode head = new ListNode();
        ListNode prev = null;
        ListNode l = head;
        while (list1 != null || list2 != null) {
            if (list1 != null && list2 != null) {
                if (list1.val > list2.val) {
                    if (l == null) {
                        l = new ListNode(list2.val);
                    } else {
                        l.val = list2.val;
                    }
                    list2 = list2.next;
                } else {
                    if (l == null) {
                        l = new ListNode(list1.val);
                    } else {
                        l.val = list1.val;
                    }
                    list1 = list1.next;
                }
            } else if (list1 == null) {
                if (l == null) {
                    l = new ListNode(list2.val);
                } else {
                    l.val = list2.val;
                }
                list2 = list2.next;
            } else {
                if (l == null) {
                    l = new ListNode(list1.val);
                } else {
                    l.val = list1.val;
                }
                list1 = list1.next;
            }
            if (prev != null) {
                prev.next = l;
            }
            prev = l;
            l = l.next;
        }
        return head;
    }
}