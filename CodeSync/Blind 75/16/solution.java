/*
 * Platform: LeetCode
 * Problem: 16
 * URL: https://leetcode.com/problems/maximum-subarray/submissions/2208720154/?utm=codolio
 * Language: Java
 * Difficulty: Unknown
 * Topics: Uncategorized
 * Runtime: 1 ms
 * Memory: 76.86 MB
 * Synced: 2026-12-04T04:46:31.961Z
 */

1class Solution {
2    public int maxSubArray(int[] nums) {
3        int curr = nums[0],maxSum = nums[0];
4
5        for (int i = 1; i < nums.length; i++) {
6            curr = Math.max(nums[i], curr + nums[i]);
7            maxSum = Math.max(maxSum, curr);
8        }
9        return maxSum;
10    }
11}
