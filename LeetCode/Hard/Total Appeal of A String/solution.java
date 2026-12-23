class Solution {
    public long appealSum(String s) {
        int[] last = new int[26];
        long sum = 0, ans = 0;

        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';

            sum += i + 1 - last[c];
            ans += sum;

            last[c] = i + 1;
        }

        return ans;
    }
}