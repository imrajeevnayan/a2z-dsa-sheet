class Solution {
    public String resultingString(String s) {
        StringBuilder st = new StringBuilder();

        for (char ch : s.toCharArray()) {
            int n = st.length();

            if (n > 0 && isConsecutive(st.charAt(n - 1), ch))  st.deleteCharAt(n - 1); // remove pair
            else st.append(ch);
        }
        return st.toString();
    }
    private boolean isConsecutive(char a, char b) {
        int diff = Math.abs(a - b);
        return diff == 1 || diff == 25;
    }
}