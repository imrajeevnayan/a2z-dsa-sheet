/*
 * Platform: InterviewBit
 * Problem: Intersection Of Sorted Arrays
 * URL: https://www.interviewbit.com/problems/intersection-of-sorted-arrays/
 * Language: Java
 * Difficulty: Easy
 * Topics: Programming, Two Pointers, Description, Discussion, Submissions, Hints, 56.5%
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-21T17:24:02.142Z
 */

public class Solution {
    public ArrayList<Integer> intersect(final List<Integer> A, final List<Integer> B) {
        ArrayList<Integer> ans = new ArrayList<>();
        int i = 0, j = 0;

        while (i < A.size() && j < B.size()) {
            if (A.get(i).equals(B.get(j))) {
                ans.add(A.get(i));
                i++;
                j++;
            } else if (A.get(i) < B.get(j)) {
                i++;
            } else {
                j++;
            }
        }

        return ans;
    }
}
