/*
 * Platform: InterviewBit
 * Problem: Sort List
 * URL: https://www.interviewbit.com/problems/sort-list/
 * Language: Java
 * Difficulty: Medium
 * Topics: Programming, Linked Lists, Description, Discussion, Submissions, Hints, Even Reverse 46 Minutes Medium Asked in:, Kth Node From Middle 30 Minutes Easy Asked in:
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-05T09:57:21.014Z
 */

}

        ListNode secondHalf = slow.next;
        slow.next = null; // split

        ListNode left = sortList(A);
        ListNode right = sortList(secondHalf);

        return merge(left, right);
    }

    private ListNode merge(ListNode l1, ListNode l2) {

        ListNode dummy = new ListNode(0);
        ListNode curr = dummy;

        while (l1 != null && l2 != null) {

            if (l1.val <= l2.val) {
                curr.next = l1;
                l1 = l1.next;
            } else {
                curr.next = l2;
                l2 = l2.next;
            }

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        ListNode fast = A.next;

        ListNode slow = A;

        // Find middle
        

        if (A == null || A.next == null)  return A;
    public ListNode sortList(ListNode A) {

public class Solution {
            curr = curr.next;
