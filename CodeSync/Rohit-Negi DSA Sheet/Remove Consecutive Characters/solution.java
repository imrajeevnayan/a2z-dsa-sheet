/*
 * Platform: InterviewBit
 * Problem: Remove Consecutive Characters
 * URL: https://www.interviewbit.com/problems/remove-consecutive-characters/
 * Language: Java
 * Difficulty: Easy
 * Topics: Programming, Strings, Upcoming Masterclass: Master Claude Code, Cursor & AI Agents Register Now ->, Description, Discussion, Submissions, Hints
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2027-01-01T08:14:53.778Z
 */

public class Solution {
    public String solve(String A, int B) {
        StringBuilder ans = new StringBuilder();

        int i = 0;
        while (i < A.length()) {
            int j = i;

            while (j < A.length() && A.charAt(i) == A.charAt(j))
                j++;

            if (j - i != B)
                ans.append(A.substring(i, j));

            i = j;
        }

        return ans.toString();
    }
}
