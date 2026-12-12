/*
 * Platform: InterviewBit
 * Problem: Deserialize
 * URL: https://www.interviewbit.com/problems/deserialize/
 * Language: Java
 * Difficulty: Medium
 * Topics: Programming, Strings, Description, Discussion, Submissions, Hints, Amazing Subarrays 26 Minutes Easy Asked in:, String Inversion 12 Minutes Very Easy Asked in:
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-12T11:01:48.627Z
 */

public class Solution {
    public ArrayList<String> deserialize(String A) {
        ArrayList<String> ans = new ArrayList<>();
        int i = 0;
        int n = A.length();

        while (i < n) {

            StringBuilder word = new StringBuilder();

            // Read the word
            while (i < n && Character.isLowerCase(A.charAt(i))) {
                word.append(A.charAt(i));
                i++;
            }

            // Skip the length digits
            while (i < n && Character.isDigit(A.charAt(i))) {
                i++;
            }

            // Skip '~'
            if (i < n && A.charAt(i) == '~') {
                i++;
            }

            ans.add(word.toString());
        }

        return ans;
    }
}
