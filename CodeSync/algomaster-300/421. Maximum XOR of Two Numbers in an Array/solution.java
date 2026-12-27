/*
 * Platform: LeetCode
 * Problem: 421. Maximum XOR of Two Numbers in an Array
 * URL: https://leetcode.com/problems/maximum-xor-of-two-numbers-in-an-array/
 * Language: Java
 * Difficulty: Medium
 * Topics: Uncategorized
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-27T17:29:04.738Z
 */

class Solution {
    public int findMaximumXOR(int[] nums) {
        int max = 0, mask = 0;

        for (int bit = 31; bit >= 0; bit--) {

            mask |= (1 << bit);

            HashSet<Integer> set = new HashSet<>();

            for (int num : nums) set.add(num & mask);
            
            int candidate = max | (1 << bit);

            for (int prefix : set) {
                if (set.contains(prefix ^ candidate)) {
                    max = candidate;
                    break;
                }
            }
        }
