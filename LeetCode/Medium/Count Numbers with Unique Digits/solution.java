class Solution {
    public int countNumbersWithUniqueDigits(int n) {
        if (n == 0)  return 1;
    
        int ans = 10;   // count for 0-9
        int unique = 9; // count for first digit
        int available = 9;

        for (int i = 2; i <= n && available > 0; i++) {
            unique *= available;
            ans += unique;
            available--;
        }
        return ans;
    }
}