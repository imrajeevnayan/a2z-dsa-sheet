/*
 * Platform: InterviewBit
 * Problem: Sort List
 * URL: https://www.interviewbit.com/problems/sort-list/
 * Language: Java
 * Difficulty: Medium
 * Topics: Programming, Linked Lists, Description, Discussion, Submissions, Hints, Even Reverse 46 Minutes Medium Asked in:, Kth Node From Middle 30 Minutes Easy Asked in:
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-05T10:03:03.015Z
 */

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

            curr = curr.next;
        }


    private ListNode merge(ListNode l1, ListNode l2) {
        return merge(left, right);
    }
        ListNode right = sortList(secondHalf);


        ListNode left = sortList(A);
        slow.next = null; // split
        ListNode secondHalf = slow.next;

        }
            fast = fast.next.next;
            slow = slow.next;
        while (fast != null && fast.next != null) {

        ListNode slow = A;
        ListNode fast = A.next;
        // Find middle
        

        if (A == null || A.next == null)  return A;
    public ListNode sortList(ListNode A) {
public class Solution {
