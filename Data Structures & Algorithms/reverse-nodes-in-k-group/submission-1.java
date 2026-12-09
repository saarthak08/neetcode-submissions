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
    public ListNode reverseKGroup(ListNode head, int k) {
        if (k == 1) {
            return head;
        }
        int size = 0;
        ListNode itr = head;
        while (itr != null) {
            size++;
            itr = itr.next;
        }
        int index = 0;
        ListNode prev = null;
        itr = head;
        while (index + k <= size && itr != null) {
            ArrayList<ListNode> res = reverseGroup(prev, itr, k);
            itr = res.get(0);
            prev = res.get(1);
            if (index == 0) {
                head = res.get(2);
            }
            index = index + k;
        }
        return head;
    }

    public ArrayList<ListNode> reverseGroup(ListNode prevHead, ListNode head, int k) {
        int index = 0;
        ListNode itr = head;
        ListNode itrPrev = null;
        while (index != k) {
            index++;
            ListNode temp = itr.next;
            itr.next = itrPrev;
            itrPrev = itr;
            itr = temp;
        }
        if (prevHead != null) {
            prevHead.next = itrPrev;
        }
        head.next = itr;
        ArrayList<ListNode> res = new ArrayList<>();
        res.add(itr);
        res.add(head);
        res.add(itrPrev);
        return res;
    }
}
