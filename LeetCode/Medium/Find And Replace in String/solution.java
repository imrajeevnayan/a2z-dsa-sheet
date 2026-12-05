class Solution {
    public String findReplaceString(String s, int[] indices,String[] sources, String[] targets) {
        int n = indices.length;
        int[] match = new int[s.length()];
        Arrays.fill(match, -1);
        for (int i = 0; i < n; i++) {
            int idx = indices[i];
            if (s.startsWith(sources[i], idx)) match[idx] = i;
        }
        StringBuilder ans = new StringBuilder();
        int i = 0;
        while (i < s.length()) {
            if (match[i] >= 0) {
                int op = match[i];
                ans.append(targets[op]);
                i += sources[op].length();
             } 
            else {
                ans.append(s.charAt(i));
                i++;
            }
        }
        return ans.toString();
    }
}