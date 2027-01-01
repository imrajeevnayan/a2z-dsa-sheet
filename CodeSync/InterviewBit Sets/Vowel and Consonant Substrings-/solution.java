/*
 * Platform: InterviewBit
 * Problem: Vowel and Consonant Substrings!
 * URL: https://www.interviewbit.com/problems/vowel-and-consonant-substrings/
 * Language: Java
 * Difficulty: Easy
 * Topics: Programming, Strings, Description, Discussion, Submissions, Hints, Amazing Subarrays 26 Minutes Easy Asked in:, String Inversion 12 Minutes Very Easy Asked in:
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2027-01-01T08:08:59.778Z
 */

public class Solution {
    private static final int MOD = 1000000007;

    public int solve(String A) {
        int n = A.length();
        long vowels = 0, consonants = 0;
        for (char c : A.toCharArray()) {
            if (isVowel(c)) vowels++;
            else consonants++;
        }

        long result = 0;

        for (char c : A.toCharArray()) {
            if (isVowel(c)) {
                result += consonants;
                result %= MOD;
                vowels--; 
            } else {
                result += vowels;
                result %= MOD;
                consonants--; 
            }
        }

        return (int) result;
    }

    private boolean isVowel(char c) {
        return "aeiou".indexOf(c) != -1;
    }
}
