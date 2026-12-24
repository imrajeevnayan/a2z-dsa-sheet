/*
 * Platform: InterviewBit
 * Problem: Sort by Color
 * URL: https://www.interviewbit.com/problems/sort-by-color/
 * Language: Java
 * Difficulty: Medium
 * Topics: Programming, Two Pointers, Description, Discussion, Submissions, Hints, 58.8%
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-24T18:37:34.345Z
 */

public class Solution {
    public void sortColors(ArrayList<Integer> a) {
        int low = 0, mid = 0, high = a.size() - 1;

        while (mid <= high) {
            if (a.get(mid) == 0) {
                int temp = a.get(low);
                a.set(low, a.get(mid));
                a.set(mid, temp);
                low++;
                mid++;
            } else if (a.get(mid) == 1) {
                mid++;
            } else {
                int temp = a.get(high);
                a.set(high, a.get(mid));
                a.set(mid, temp);
                high--;
            }
        }
    }
}
