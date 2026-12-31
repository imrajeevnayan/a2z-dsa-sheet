/*
 * Platform: LeetCode
 * Problem: 141. Linked List Cycle
 * URL: https://leetcode.com/problems/linked-list-cycle/
 * Language: Java
 * Difficulty: Easy
 * Topics: Uncategorized
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-31T10:56:52.568Z
 */

public class Solution {
    public boolean hasCycle(ListNode head) {
        ListNode slow = head, fast = head;
        
        while (fast != null && fast.next != null) {
            slow = slow.next;      // 1 step
            fast = fast.next.next; // 2 steps
            
            if (slow == fast) return true; // mil gaye = cycle hai
        }
        return false; // fast null tak pahunch gaya = no cycle
    }
}
