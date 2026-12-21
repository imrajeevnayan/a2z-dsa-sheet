class Solution {
    String a, b;
    Set<String> visited = new HashSet<>();

    public boolean possiblyEquals(String s1, String s2) {
        a = s1;
        b = s2;
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == a.length() && j == b.length())
            return diff == 0;

        String key = i + "," + j + "," + diff;
        if (!visited.add(key)) return false;

        int num = 0;

        for (int k = i; k < a.length() && k < i + 3
                && Character.isDigit(a.charAt(k)); k++) {
            num = num * 10 + a.charAt(k) - '0';
            if (dfs(k + 1, j, diff + num)) return true;
        }

        num = 0;

        for (int k = j; k < b.length() && k < j + 3
                && Character.isDigit(b.charAt(k)); k++) {
            num = num * 10 + b.charAt(k) - '0';
            if (dfs(i, k + 1, diff - num)) return true;
        }

        if (diff > 0 && j < b.length()
                && Character.isLetter(b.charAt(j))) {
            if (dfs(i, j + 1, diff - 1)) return true;
        }

        if (diff < 0 && i < a.length()
                && Character.isLetter(a.charAt(i))) {
            if (dfs(i + 1, j, diff + 1)) return true;
        }

        if (diff == 0 && i < a.length() && j < b.length()
                && Character.isLetter(a.charAt(i))
                && Character.isLetter(b.charAt(j))
                && a.charAt(i) == b.charAt(j)) {
            if (dfs(i + 1, j + 1, 0)) return true;
        }

        return false;
    }
}