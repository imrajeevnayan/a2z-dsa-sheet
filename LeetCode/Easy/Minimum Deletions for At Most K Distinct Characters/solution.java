class Solution {
    public int minDeletion(String s, int k) {
        int[] freq = new int[26];

        for (char c : s.toCharArray()) freq[c - 'a']++;
        

        Arrays.sort(freq);

        int distinct = 0;
        for (int f : freq) {
            if (f > 0) distinct++;
        }

        int ans = 0;
        for (int f : freq) {
            if (distinct <= k) break;
            if (f > 0) {
                ans += f;
                distinct--;
            }
        }

        return ans;
    }
}