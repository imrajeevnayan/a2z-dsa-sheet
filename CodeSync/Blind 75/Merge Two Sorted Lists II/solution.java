/*
 * Platform: InterviewBit
 * Problem: Merge Two Sorted Lists II
 * URL: https://www.interviewbit.com/problems/merge-two-sorted-lists-ii/
 * Language: Java
 * Difficulty: Medium
 * Topics: Programming, Two Pointers, Description, Discussion, Submissions, Hints, 51.9%
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-20T08:55:54.715Z
 */

public class Solution {
    public void merge(ArrayList<Integer> a, ArrayList<Integer> b) {
        int m = a.size(), n = b.size();

        for (int i = 0; i < n; i++) a.add(0);

        int i = m - 1, j = n - 1, k = m + n - 1;

        while (j >= 0) {
            if (i >= 0 && a.get(i) > b.get(j))
                a.set(k--, a.get(i--));
            else
                a.set(k--, b.get(j--));
        }
    }
}
