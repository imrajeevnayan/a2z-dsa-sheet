class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {

        boolean[][] allowed = new boolean[128][128];

        for (char[] m : mappings) {
            allowed[m[0]][m[1]] = true;
        }

        int n = s.length();
        int m = sub.length();

        for (int i = 0; i <= n - m; i++) {

            boolean match = true;

            for (int j = 0; j < m; j++) {

                char sc = s.charAt(i + j);
                char pc = sub.charAt(j);

                if (sc == pc)
                    continue;

                if (!allowed[pc][sc]) {
                    match = false;
                    break;
                }
            }

            if (match)
                return true;
        }

        return false;
    }
}
