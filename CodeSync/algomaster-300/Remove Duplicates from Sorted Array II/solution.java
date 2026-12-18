/*
 * Platform: InterviewBit
 * Problem: Remove Duplicates from Sorted Array II
 * URL: https://www.interviewbit.com/problems/remove-duplicates-from-sorted-array-ii/
 * Language: Java
 * Difficulty: Medium
 * Topics: Programming, Two Pointers, Description, Discussion, Submissions, Hints, 48.6%
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-18T07:07:09.234Z
 */

public class Solution {
    public int removeDuplicates(ArrayList<Integer> a) {
        int j = 0;

        for (int i = 0; i < a.size(); i++) {
            if (j < 2 || !a.get(i).equals(a.get(j - 2))) {
                a.set(j, a.get(i));
                j++;
            }
        }

        return j;
    }
}
