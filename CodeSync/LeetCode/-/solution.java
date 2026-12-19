/*
 * Platform: LeetCode
 * Problem: -
 * URL: https://leetcode.com/problems/custom-sort-string/submissions/2220264474/?envType=problem-list-v2&envId=da2hb3jj
 * Language: Java
 * Difficulty: Unknown
 * Topics: Uncategorized
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-19T08:16:00.985Z
 */

1class Solution {
2    public String customSortString(String order, String s) {
3        int[] freq = new int[26];
4        StringBuilder sb = new StringBuilder();
5
6        for (char c : s.toCharArray()) freq[c - 'a']++;
7        
8        for (char c : order.toCharArray()) {
9            while (freq[c - 'a'] > 0) {
10                sb.append(c);
11                freq[c - 'a']--;
12            }
13        }
14
15        for (char c = 'a'; c <= 'z'; c++) {
16            while (freq[c - 'a'] > 0) {
17                sb.append(c);
18                freq[c - 'a']--;
19            }
20        }
21
22        return sb.toString();
23    }
24}
