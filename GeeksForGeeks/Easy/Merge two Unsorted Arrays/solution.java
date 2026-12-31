
class Solution {
    public int[] sortedMerge(int[] a, int[] b) {
        int n = a.length, m = b.length;
        int[] ans = new int[n + m];

        for (int i = 0; i < n; i++)
            ans[i] = a[i];

        for (int i = 0; i < m; i++)
            ans[n + i] = b[i];

        Arrays.sort(ans);
        return ans;
    }
}
