class Solution {
    public int minTime(int[] times) {
        Arrays.sort(times);
        int n = times.length;
        int ans = 0;

        while (n > 3) {
            int a = times[0];
            int b = times[1];
            int y = times[n - 2];
            int z = times[n - 1];

            ans += Math.min(a + 2 * b + z, 2 * a + y + z);
            n -= 2;
        }

        if (n == 3) ans += times[0] + times[1] + times[2];
        else if (n == 2) ans += times[1];
        else if (n == 1) ans += times[0];

        return ans;
    }
}