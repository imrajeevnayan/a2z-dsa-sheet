class Solution {
    public boolean isRotatedPalindrome(String s) {
        int n = s.length();
        String str = s + s;

        for (int i = 0; i < n; i++) {
            int left = i, right = i + n - 1;
            boolean isPalindrome = true;

            while (left < right) {
                if (str.charAt(left) != str.charAt(right)) {
                    isPalindrome = false;
                    break;
                }
                left++;
                right--;
            }

            if (isPalindrome) return true;
        }
        return false;
    }
}