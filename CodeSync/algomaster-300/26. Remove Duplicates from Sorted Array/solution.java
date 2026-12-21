/*
 * Platform: LeetCode
 * Problem: 26. Remove Duplicates from Sorted Array
 * URL: https://leetcode.com/problems/remove-duplicates-from-sorted-array/
 * Language: Java
 * Difficulty: Easy
 * Topics: Uncategorized
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-21T17:25:45.530Z
 */

class Solution {
    public int removeDuplicates(int[] nums) {
        if (nums.length == 0) return 0;
        
        int i = 0; // Pointer for last unique element
        
        for (int j = 1; j < nums.length; j++) {
            // Agar naya element mila jo previous unique se alag hai
            if (nums[j] != nums[i]) {
                i++;
                nums[i] = nums[j];
            }
        }
        
        // i index tak unique elements hain, toh count = i + 1
        return i + 1;
    }
}
