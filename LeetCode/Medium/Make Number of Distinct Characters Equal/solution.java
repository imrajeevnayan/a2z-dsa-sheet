class Solution {
    public boolean isItPossible(String word1, String word2) {

        int[] freq1 = new int[26];
        int[] freq2 = new int[26];

        for (char ch : word1.toCharArray())  freq1[ch - 'a']++;

        for (char ch : word2.toCharArray()) freq2[ch - 'a']++;
        

        int distinct1 = 0, distinct2 = 0;

        for (int i = 0; i < 26; i++) {
            if (freq1[i] > 0) distinct1++;
            if (freq2[i] > 0) distinct2++;
        }

        for (int i = 0; i < 26; i++) {
            if (freq1[i] == 0) continue;

            for (int j = 0; j < 26; j++) {

                if (freq2[j] == 0) continue;

                int d1 = distinct1;
                int d2 = distinct2;

                if (i == j) {
                    if (d1 == d2) return true;
                    continue;
                }

                // remove i from word1
                if (freq1[i] == 1) d1--;

                // add j to word1
                if (freq1[j] == 0) d1++;

                // remove j from word2
                if (freq2[j] == 1) d2--;

                // add i to word2
                if (freq2[i] == 0) d2++;

                if (d1 == d2) return true;
            }
        }

        return false;
    }
}