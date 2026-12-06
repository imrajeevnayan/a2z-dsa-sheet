class Solution {
    public int countValues(int n) {

        int zeroBits = 0;

        while (n > 0) {
            if ((n & 1) == 0) {
                zeroBits++;
            }
            n >>= 1;
        }

        return 1 << zeroBits;
    }
}