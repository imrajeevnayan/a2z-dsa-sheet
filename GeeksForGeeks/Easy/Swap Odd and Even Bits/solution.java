class Solution {
    public int swapBits(int n) {

        int oddBits = n & 0x55555555;
        int evenBits = n & 0xAAAAAAAA;

        oddBits <<= 1;
        evenBits >>= 1;

        return oddBits | evenBits;
    }
}