/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        if (head == null) {
            return null;
        }
        Map<Node, Node> oldNodeToNewNode = new HashMap<>();
        Node temp = head;
        Node cloneHead = new Node(head.val);
        Node temp2 = cloneHead;
        oldNodeToNewNode.put(temp, temp2);
        temp = temp.next;
        while (temp != null) {
            temp2.next = new Node(temp.val);
            temp2 = temp2.next;
            oldNodeToNewNode.put(temp, temp2);
            temp = temp.next;
        }
        temp = head;
        temp2 = cloneHead;
        while (temp != null) {
            if (temp.random != null) {
                temp2.random = oldNodeToNewNode.get(temp.random);
            }
            temp = temp.next;
            temp2 = temp2.next;
        }
        return cloneHead;
    }
}
