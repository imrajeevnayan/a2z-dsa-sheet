class Solution {
    public String smallestBeautifulString(String s, int k) {

        char[] arr = s.toCharArray();
        int n = arr.length;

        for (int i = n - 1; i >= 0; i--) {

            // Try making arr[i] bigger
            for (char ch = (char)(arr[i] + 1);
                 ch < 'a' + k;
                 ch++) {

                // Check if ch can be placed at i
                if (i > 0 && arr[i - 1] == ch) continue;
                if (i > 1 && arr[i - 2] == ch) continue;

                arr[i] = ch;

                // Build smallest valid suffix
                for (int j = i + 1; j < n; j++) {

                    for (char c = 'a'; c < 'a' + k; c++) {

                        if (j > 0 && arr[j - 1] == c) continue;
                        if (j > 1 && arr[j - 2] == c) continue;

                        arr[j] = c;
                        break;
                    }
                }

                return new String(arr);
            }
        }

        return "";
    }
}