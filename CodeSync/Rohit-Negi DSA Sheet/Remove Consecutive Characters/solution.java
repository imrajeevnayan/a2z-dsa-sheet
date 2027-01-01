/*
 * Platform: InterviewBit
 * Problem: Remove Consecutive Characters
 * URL: https://www.interviewbit.com/problems/remove-consecutive-characters/
 * Language: Java
 * Difficulty: Easy
 * Topics: Programming, Strings, Upcoming Masterclass: Master Claude Code, Cursor & AI Agents Register Now ->, Description, Discussion, Submissions, Hints
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2027-01-01T08:10:26.862Z
 */

public class Solution {
    public String solve(String A, int B) {
        StringBuilder sb = new StringBuilder();
        int count = 1;
        for (int i = 1; i < A.length(); i++) {
            if (A.charAt(i) == A.charAt(i - 1))count++;
            else {
                if (count != B) {
                    while (count-- > 0) {
                        sb.append(A.charAt(i - 1));
                    }
                }
                count = 1;
            }
        }
        if (count != B) {
            while (count-- > 0) {
                sb.append(A.charAt(A.length() - 1));
            }
        }
        return sb.toString();
    }
}
