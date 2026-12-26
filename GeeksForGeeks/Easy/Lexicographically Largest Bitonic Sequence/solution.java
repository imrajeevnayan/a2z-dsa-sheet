class Solution {
    public int[] bitonicArray(int n, int l, int r) {
        long diff = (long) r - l;

        if (diff < (n / 2)) return new int[]{-1};

        int peak = (int) Math.max(1L, n - 1L - diff);
        int[] ans = new int[n];

        for (int i = 0; i <= peak; i++) {
            ans[i] = r - peak + i;
        }

        for (int i = peak + 1; i < n; i++) {
            ans[i] = r - (i - peak);
        }

        return ans;
    }
}