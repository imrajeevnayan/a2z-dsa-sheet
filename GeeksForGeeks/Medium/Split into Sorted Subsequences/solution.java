class Solution {
    public int minDecreasingSub(ArrayList<Integer> arr) {
        int n = arr.size();
        int[] dp = new int[n];
        int len = 0;

        for (int x : arr) {
            int low = 0, high = len;

            while (low < high) {
                int mid = low + (high - low) / 2;

                if (dp[mid] > x)
                    high = mid;
                else
                    low = mid + 1;
            }

            dp[low] = x;

            if (low == len) len++;
        }

        return len;
    }
}