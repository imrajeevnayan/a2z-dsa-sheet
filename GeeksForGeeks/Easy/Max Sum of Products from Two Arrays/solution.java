
class Solution {
    public int maxProductSum(int[] a, int[] b) {
        Arrays.sort(a);
        Arrays.sort(b);

        int ans = 0;

        for (int i = 0; i < a.length; i++) {
            ans += a[i] * b[i];
        }

        return ans;
    }
}