class Solution {
    public Node insertNodeAtPos(Node head, int pos, int x) {
        Node newNode = new Node(x);

        // Insert at beginning
        if (pos == 0) {
            Node tail = head;

            while (tail.next != head) {
                tail = tail.next;
            }

            newNode.next = head;
            tail.next = newNode;

            return newNode;
        }

        // Reach (pos - 1)th node
        Node curr = head;
        for (int i = 0; i < pos - 1; i++) {
            curr = curr.next;
        }

        newNode.next = curr.next;
        curr.next = newNode;

        return head;
    }
}