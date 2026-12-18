class Solution {
    public static int vowelCount(String s) {
        int[] freq = new int[5];
        String vowels = "aeiou";

        for (char c : s.toCharArray()) {
            int index = vowels.indexOf(c);
            if (index != -1) freq[index]++;
        }

        int count = 0;
        int result = 1;

        for (int f : freq) {
            if (f > 0) {
                count++;
                result *= f;
            }
        }

        for (int i = 2; i <= count; i++) {
            result *= i;
        }

        return count == 0 ? 0 : result;
    }
}
