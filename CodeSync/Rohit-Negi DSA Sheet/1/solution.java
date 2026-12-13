/*
 * Platform: LeetCode
 * Problem: 1
 * URL: https://leetcode.com/problems/minimum-cost-for-tickets/submissions/2216308778/?envType=problem-list-v2&envId=dwgzxnyj
 * Language: Java
 * Difficulty: Unknown
 * Topics: Uncategorized
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-13T16:56:50.115Z
 */

class Solution {
    public int mincostTickets(int[] days, int[] costs) {
        Integer[] dp = new Integer[days.length];
        return solve(0, days, costs, dp);
    }

    private int solve(int i, int[] days, int[] costs, Integer[] dp) {
        if (i >= days.length) return 0;
        if (dp[i] != null) return dp[i];
        

        // 1-day pass
        int cost1 = costs[0] + solve(i + 1, days, costs, dp);

        // 7-day pass
        int j = i;
        while (j < days.length && days[j] < days[i] + 7)  j++;
        
        int cost7 = costs[1] + solve(j, days, costs, dp);

        // 30-day pass
