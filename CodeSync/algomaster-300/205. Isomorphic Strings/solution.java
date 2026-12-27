/*
 * Platform: LeetCode
 * Problem: 205. Isomorphic Strings
 * URL: https://leetcode.com/problems/isomorphic-strings/
 * Language: Java
 * Difficulty: Easy
 * Topics: Uncategorized
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-27T16:41:05.922Z
 */

class Solution {
    public boolean isIsomorphic(String s, String t) {
        int[] mapS = new int[256];
        int[] mapT = new int[256];

        for (int i = 0; i < s.length(); i++) {
            char c1 = s.charAt(i);
            char c2 = t.charAt(i);

            if (mapS[c1] != mapT[c2]) return false;
            

            mapS[c1] = i + 1;
            mapT[c2] = i + 1;
        }

        return true;
    }
}
