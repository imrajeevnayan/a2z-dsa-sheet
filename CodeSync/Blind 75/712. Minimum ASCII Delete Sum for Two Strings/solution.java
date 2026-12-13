/*
 * Platform: LeetCode
 * Problem: 712. Minimum ASCII Delete Sum for Two Strings
 * URL: https://leetcode.com/problems/minimum-ascii-delete-sum-for-two-strings/
 * Language: Java
 * Difficulty: Medium
 * Topics: String, Dynamic Programming, Longest Common Subsequence
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-13T17:05:07.504Z
 */

class Solution {
    int[][] memo;

    public int minimumDeleteSum(String s1, String s2) {
        memo = new int[s1.length()][s2.length()];

        for (int[] row : memo) {
            Arrays.fill(row, -1);
        }

        return solve(s1, s2, 0, 0);
    }

    private int solve(String s1, String s2, int i, int j) {
        // s1 is finished -> delete remaining characters of s2
        if (i == s1.length()) {
            int sum = 0;
            for (int k = j; k < s2.length(); k++) {
                sum += s2.charAt(k);
            }
            return sum;
