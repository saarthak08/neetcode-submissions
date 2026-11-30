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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int len = 0;
        ListNode temp = head;
        while (temp != null) {
            len++;
            temp = temp.next;
        }
        int nFront = len - (n - 1);
        int index = 0;
        temp = head;
        ListNode tempPrev = null;
        while (temp != null) {
            if (index == nFront - 1) {
                if (tempPrev == null) {
                    return temp.next;
                }
                tempPrev.next = temp.next;
                break;
            }
            tempPrev = temp;
            temp = temp.next;
            index++;
        }
        return head;
    }
}
