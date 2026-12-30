class Solution {
    public int minCost(int[] nums, int k) {
        int n = nums.length;
        int[] dp = new int[n + 1];
        Arrays.fill(dp, Integer.MAX_VALUE);
        dp[0] = 0;

        for (int i = 1; i <= n; i++) {
            int[] freq = new int[n];
            int cost = 0;

            for (int j = i - 1; j >= 0; j--) {
                freq[nums[j]]++;

                if (freq[nums[j]] == 2) cost += 2;
                else if (freq[nums[j]] > 2) cost++;

                dp[i] = Math.min(dp[i], dp[j] + k + cost);
            }
        }

        return dp[n];
    }
}