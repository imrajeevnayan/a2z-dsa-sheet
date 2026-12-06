class Solution {
    public int mthHalf(int n, int m) {

        for (int i = 1; i < m; i++) {
            n /= 2;
        }
        return n;
    }
}