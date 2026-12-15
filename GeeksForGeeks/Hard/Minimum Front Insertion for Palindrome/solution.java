class Solution {
    public int minChar(String s) {
        String rev = new StringBuilder(s).reverse().toString();
        String str = s + "$" + rev;

        int[] lps = new int[str.length()];

        int i = 1, len = 0;

        while (i < str.length()) {
            if (str.charAt(i) == str.charAt(len)) {
                lps[i] = ++len;
                i++;
            } else {
                if (len != 0) {
                    len = lps[len - 1];
                } else {
                    lps[i] = 0;
                    i++;
                }
            }
        }

        return s.length() - lps[str.length() - 1];
    }
}