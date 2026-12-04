/*
 * Platform: LeetCode
 * Problem: -
 * URL: https://leetcode.com/problems/maximum-subarray/submissions/2208720154/?utm=codolio
 * Language: Java
 * Difficulty: Unknown
 * Topics: Uncategorized
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-04T04:46:29.411Z
 */

class Solution {
    public int maxSubArray(int[] nums) {
        int curr = nums[0],maxSum = nums[0];

        for (int i = 1; i < nums.length; i++) {
            curr = Math.max(nums[i], curr + nums[i]);
            maxSum = Math.max(maxSum, curr);
        }
        return maxSum;
    }
}
