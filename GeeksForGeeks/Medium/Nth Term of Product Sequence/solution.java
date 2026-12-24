class Solution {
    static final long MOD = 1000000007L;

    public int findNthTerm(int n, int[] arr) {
        int k = arr.length;
        if (n < k) return arr[n];

        long[] dp = new long[n + 1];
        long product = 1;

        for (int i = 0; i < k; i++) {
            dp[i] = arr[i] % MOD;
            product = product * dp[i] % MOD;
        }

        for (int i = k; i <= n; i++) {
            dp[i] = product;

            product = product * dp[i] % MOD;
            product = product * power(dp[i - k], MOD - 2) % MOD;
        }

        return (int) dp[n];
    }

    long power(long a, long b) {
        long res = 1;

        while (b > 0) {
            if ((b & 1) == 1)
                res = res * a % MOD;

            a = a * a % MOD;
            b >>= 1;
        }

        return res;
    }
}