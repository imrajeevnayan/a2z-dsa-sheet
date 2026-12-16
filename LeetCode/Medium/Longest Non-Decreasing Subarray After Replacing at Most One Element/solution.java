class Solution {
    public int longestSubarray(int[] nums) {
        int n = nums.length;

        int[] pref = new int[n];
        int[] suff = new int[n];

        pref[0] = 1;
        for (int i = 1; i < n; i++) {
            pref[i] = (nums[i] >= nums[i - 1])
                    ? pref[i - 1] + 1
                    : 1;
        }

        suff[n - 1] = 1;
        for (int i = n - 2; i >= 0; i--) {
            suff[i] = (nums[i] <= nums[i + 1])
                    ? suff[i + 1] + 1
                    : 1;
        }

        int ans = 1;

        for (int len : pref) {
            ans = Math.max(ans, len);
        }

        for (int i = 0; i < n; i++) {

            int left = (i > 0) ? pref[i - 1] : 0;
            int right = (i < n - 1) ? suff[i + 1] : 0;

            if (i == 0 || i == n - 1) {
                ans = Math.max(ans, left + right + 1);
                continue;
            }

            if (nums[i - 1] <= nums[i + 1]) {
                ans = Math.max(ans, left + right + 1);
            } else {
                ans = Math.max(ans,
                        Math.max(left + 1, right + 1));
            }
        }

        return Math.min(ans, n);
    }
}