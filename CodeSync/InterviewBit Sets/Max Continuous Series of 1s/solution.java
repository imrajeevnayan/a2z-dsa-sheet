/*
 * Platform: InterviewBit
 * Problem: Max Continuous Series of 1s
 * URL: https://www.interviewbit.com/problems/max-continuous-series-of-1s/
 * Language: Java
 * Difficulty: Medium
 * Topics: Programming, Two Pointers, Description, Discussion, Submissions, Hints, 40.0%
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-19T05:57:07.395Z
 */

public class Solution {
    public ArrayList<Integer> maxone(ArrayList<Integer> A, int B) {
        int left = 0, zeros = 0;
        int maxLen = 0, start = 0;

        for (int right = 0; right < A.size(); right++) {
            if (A.get(right) == 0) zeros++;

            while (zeros > B) {
                if (A.get(left) == 0) zeros--;
                left++;
            }

            if (right - left + 1 > maxLen) {
                maxLen = right - left + 1;
                start = left;
            }
        }

        ArrayList<Integer> ans = new ArrayList<>();

        for (int i = start; i < start + maxLen; i++) {
            ans.add(i);
        }

        return ans;
    }
}
