/*
 * Platform: LeetCode
 * Problem: 983. Minimum Cost For Tickets
 * URL: https://leetcode.com/problems/minimum-cost-for-tickets/
 * Language: Java
 * Difficulty: Medium
 * Topics: Array, Dynamic Programming
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-13T16:55:00.415Z
 */

class Solution {

    private int[] days;
    private int[] costs;
    private Integer[] dp;

    public int mincostTickets(int[] days, int[] costs) {
        this.days = days;
        this.costs = costs;
        dp = new Integer[days.length];

        return dfs(0);
    }

    private int dfs(int i) {
        if (i >= days.length) {
            return 0;
        }

        if (dp[i] != null) {
            return dp[i];
