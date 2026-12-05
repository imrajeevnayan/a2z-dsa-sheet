/*
 * Platform: LeetCode
 * Problem: 55. Jump Game
 * URL: https://leetcode.com/problems/jump-game/description/?envType=problem-list-v2&envId=dynamic-programming
 * Language: Java
 * Difficulty: Medium
 * Topics: Array, Dynamic Programming, Greedy
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-05T11:08:57.297Z
 */

class Solution {
    public boolean canJump(int[] nums) {
        int[] dp = new int[nums.length];
        Arrays.fill(dp, -1);
        return solve(nums, 0,dp);
    }
    private boolean solve(int[] nums, int i, int[] dp) {
        // Base Cases--
        if (i == nums.length - 1) return true;
        if (i >= nums.length) return false;
        if (dp[i] != -1)return dp[i] == 1;

        boolean reAns = false;
        for (int jump = 1; jump <= nums[i]; jump++) {
            if (solve(nums, i + jump, dp)) {
                reAns = true;
                break; 
            }
        }
        dp[i] = reAns ? 1 : 0;
        return reAns;
    }
}
