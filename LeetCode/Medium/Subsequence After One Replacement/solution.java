class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m) return false;

        // Check if already a subsequence
        int j = 0;
        for (int i = 0; i < m && j < n; i++) {
            if (t.charAt(i) == s.charAt(j)) {
                j++;
            }
        }
        if (j == n) return true;

        int[] pref = new int[n + 1];
        pref[0] = -1;

        int p = 0;
        for (int i = 0; i < n; i++) {
            while (p < m && t.charAt(p) != s.charAt(i)) {
                p++;
            }
            if (p == m) {
                while (i < n) {
                    pref[++i] = m;
                }
                break;
            }
            pref[i + 1] = p;
            p++;
        }

        int[] suff = new int[n + 1];
        suff[n] = m;

        p = m - 1;
        for (int i = n - 1; i >= 0; i--) {
            while (p >= 0 && t.charAt(p) != s.charAt(i)) {
                p--;
            }
            if (p < 0) {
                while (i >= 0) {
                    suff[i--] = -1;
                }
                break;
            }
            suff[i] = p;
            p--;
        }

        for (int i = 0; i < n; i++) {
            if (pref[i] < suff[i + 1] - 1) {
                return true;
            }
        }

        return false;
    }
}