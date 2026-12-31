/*
 * Platform: LeetCode
 * Problem: 88. Merge Sorted Array
 * URL: https://leetcode.com/problems/merge-sorted-array/
 * Language: Java
 * Difficulty: Easy
 * Topics: Uncategorized
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-31T10:48:39.179Z
 */

class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = m - 1;      // nums1 ka last valid element
        int j = n - 1;      // nums2 ka last element
        int k = m + n - 1;  // nums1 ki last position

        // Dono arrays ko peeche se compare karo
        while (i >= 0 && j >= 0) {
            if (nums1[i] > nums2[j]) {
                nums1[k--] = nums1[i--];
            } else {
                nums1[k--] = nums2[j--];
            }
        }

        // Agar nums2 ke elements bach gaye toh copy karo
        while (j >= 0) {
            nums1[k--] = nums2[j--];
        }
