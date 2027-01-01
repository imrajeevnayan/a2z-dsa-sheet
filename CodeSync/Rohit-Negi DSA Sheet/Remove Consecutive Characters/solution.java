/*
 * Platform: InterviewBit
 * Problem: Remove Consecutive Characters
 * URL: https://www.interviewbit.com/problems/remove-consecutive-characters/
 * Language: Java
 * Difficulty: Easy
 * Topics: Programming, Strings, Upcoming Masterclass: Master Claude Code, Cursor & AI Agents Register Now ->, Description, Discussion, Submissions, Hints
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2027-01-01T08:15:41.229Z
 */

public class Solution {
    public String solve(String A, int B) {
        StringBuilder ans = new StringBuilder();
        int count = 1;

        for (int i = 1; i <= A.length(); i++) {
            if (i < A.length() && A.charAt(i) == A.charAt(i - 1)) {
                count++;
            } else {
                if (count != B) {
                    for (int j = 0; j < count; j++) {
                        ans.append(A.charAt(i - 1));
                    }
                }
                count = 1;
            }
        }

        return ans.toString();
    }
}
