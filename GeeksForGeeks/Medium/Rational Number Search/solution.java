class Solution {
    public int findIndex(int[] a, int[] b, int p, int q) {

        int n = a.length;

        for (int i = 0; i < n; i++) {
            if (a[i] == p && b[i] == q) return i;
        }
        return -1;
    }
}