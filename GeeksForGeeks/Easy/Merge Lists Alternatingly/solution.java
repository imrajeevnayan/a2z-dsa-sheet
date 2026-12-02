class Solution {
    public ArrayList<Node> mergeList(Node head1, Node head2) {
        Node p1 = head1;
        Node p2 = head2;

        while (p1 != null && p2 != null) {
            Node next1 = p1.next;
            Node next2 = p2.next;

            p1.next = p2;
            p2.next = next1;

            p1 = next1;
            p2 = next2;
        }

        // Remaining nodes of second list
        head2 = p2;

        ArrayList<Node> ans = new ArrayList<>();
        ans.add(head1);
        ans.add(head2);

        return ans;
    }
}