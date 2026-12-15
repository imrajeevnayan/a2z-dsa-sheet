/*
 * Platform: InterviewBit
 * Problem: Remove Duplicates from Sorted List II
 * URL: https://www.interviewbit.com/problems/remove-duplicates-from-sorted-list-ii/
 * Language: Java
 * Difficulty: Medium
 * Topics: Programming, Linked Lists, Description, Discussion, Submissions, Hints, Even Reverse 46 Minutes Medium Asked in:, Kth Node From Middle 30 Minutes Easy Asked in:
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-15T06:54:05.839Z
 */

/**
 * Definition for singly-linked list.
 * class ListNode {
 *     public int val;
 *     public ListNode next;
 *     ListNode(int x) { val = x; next = null; }
 * }
 */
public class Solution {
    public ListNode deleteDuplicates(ListNode A) {
        ListNode dummy = new ListNode(0);
        dummy.next = A;

        ListNode prev = dummy;
        ListNode curr = A;

        while (curr != null) {
            boolean duplicate = false;

            while (curr.next != null && curr.val == curr.next.val) {
                duplicate = true;
                curr = curr.next;
            }

            if (duplicate) {
                prev.next = curr.next; // remove all duplicates
            } else {
