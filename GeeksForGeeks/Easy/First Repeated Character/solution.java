class Solution {
    String firstRepChar(String s) {

        boolean[] seen = new boolean[26];

        for (char ch : s.toCharArray()) {

            if (seen[ch - 'a']) return String.valueOf(ch);
            seen[ch - 'a'] = true;
        }
        return "-1";
    }
}