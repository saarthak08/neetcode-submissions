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
    public void reorderList(ListNode head) {
        ListNode mid = head;
        ListNode fstPtr = head.next;
        while (fstPtr != null && fstPtr.next != null) {
            mid = mid.next;
            fstPtr = fstPtr.next.next;
        }
        ListNode temp = mid.next;
        ListNode prev = null;
        mid.next = null;
        while (temp != null) {
            ListNode tempNext = temp.next;
            temp.next = prev;
            prev = temp;
            temp = tempNext;
        }
        ListNode firstPtr = head;
        ListNode lastPtr = prev;
        while (firstPtr != null && lastPtr != null) {
            ListNode t = firstPtr.next;
            ListNode x = lastPtr.next;
            firstPtr.next = lastPtr;
            lastPtr.next = t;
            lastPtr = x;
            firstPtr = t;
        }
    }
}
