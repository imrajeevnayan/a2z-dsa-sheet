class Solution {
    public boolean equalFrequency(String word) {
        int[] freq = new int[26];

        for (char c : word.toCharArray()) {
            freq[c - 'a']++;
        }

        for (int i = 0; i < 26; i++) {
            if (freq[i] == 0) continue;

            freq[i]--;
            int count = 0;
            boolean valid = true;

            for (int f : freq) {
                if (f == 0) continue;

                if (count == 0) count = f;
                else if (count != f) {
                    valid = false;
                    break;
                }
            }

            if (valid) return true;
            freq[i]++;
        }

        return false;
    }
}