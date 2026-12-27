class Solution {
    public String arrangeString(String s) {
        int[] freq = new int[26];
        int sum = 0;

        for (char ch : s.toCharArray()) {
            if (ch >= 'A' && ch <= 'Z') {
                freq[ch - 'A']++;
            } else {
                sum += ch - '0';
            }
        }

        StringBuilder sb = new StringBuilder();

        for (int i = 0; i < 26; i++) {
            while (freq[i]-- > 0) {
                sb.append((char) (i + 'A'));
            }
        }

        if (sum > 0) {
            sb.append(sum);
        }

        return sb.toString();
    }
}