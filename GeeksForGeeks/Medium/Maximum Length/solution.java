class Solution {
    public boolean isPossible(int a, int b, int c) {
        int max = Math.max(a, Math.max(b, c));
        int others = a + b + c - max;

        return max <= 2 * (others + 1);
    }
}