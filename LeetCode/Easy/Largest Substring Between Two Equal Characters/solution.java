class Solution {
    public int maxLengthBetweenEqualCharacters(String s) {
        int[] first = new int[26];
        Arrays.fill(first, -1);
        int max = -1;

        for (int i = 0; i < s.length(); i++) {
            int ch = s.charAt(i) - 'a';

            if (first[ch] == -1)  first[ch] = i;
            else {
                max = Math.max(max, i - first[ch] - 1);
            }
        }
        return max;
    }
}