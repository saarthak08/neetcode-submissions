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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode result = null;
        ListNode itr = result;
        int carry = 0;
        while (l1 != null || l2 != null || carry != 0) {
            int sum = (l1 != null ? l1.val : 0) + (l2 != null ? l2.val : 0) + carry;
            int nodeVal = 0;
            if (sum > 9) {
                carry = sum / 10;
                nodeVal = sum % 10;
            } else {
                carry = 0;
                nodeVal = sum;
            }
            ListNode prev = itr;
            itr = new ListNode(nodeVal);
            if (prev != null) {
                prev.next = itr;
            } else {
                result = itr;
            }
            if (l1 != null) {
                l1 = l1.next;
            }
            if (l2 != null) {
                l2 = l2.next;
            }
        }
      return result;
    }
}
