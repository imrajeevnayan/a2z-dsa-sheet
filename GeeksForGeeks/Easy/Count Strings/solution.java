class Solution {
    long countStr(int n) {
        long ans = 1;

        ans += n;
        ans += n;
        ans += (long) n * (n - 1);
        ans += (long) n * (n - 1) / 2;
        ans += (long) n * (n - 1) * (n - 2) / 2;

        return ans;
    }
}