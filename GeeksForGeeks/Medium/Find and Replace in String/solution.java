class Solution {
    public String replace(String s, ArrayList<Integer> idx, ArrayList<String> src, ArrayList<String> tar) {

        int n = s.length();
        int[] match = new int[n];
        Arrays.fill(match, -1);

        for (int i = 0; i < idx.size(); i++) {
            int pos = idx.get(i);

            if (s.startsWith(src.get(i), pos)) match[pos] = i;
        }

        StringBuilder ans = new StringBuilder();

        for (int i = 0; i < n;) {
            if (match[i] != -1) {
                int j = match[i];
                ans.append(tar.get(j));
                i += src.get(j).length();
            } else {
                ans.append(s.charAt(i));
                i++;
            }
        }

        return ans.toString();
    }
}