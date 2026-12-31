/*
 * Platform: LeetCode
 * Problem: 160. Intersection of Two Linked Lists
 * URL: https://leetcode.com/problems/intersection-of-two-linked-lists/
 * Language: Java
 * Difficulty: Easy
 * Topics: Uncategorized
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-31T10:57:25.372Z
 */

public class Solution {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        HashSet<ListNode> set = new HashSet<>();

        // List A ke saare nodes Set mein daalo
        while (headA != null) {
            set.add(headA);
            headA = headA.next;
        }

        // List B mein same node dhundo
        while (headB != null) {
            if (set.contains(headB)) return headB;
            headB = headB.next;
        }
        return null;
    }
}
