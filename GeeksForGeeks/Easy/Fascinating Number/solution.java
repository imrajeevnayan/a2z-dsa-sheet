class Solution {
    boolean fascinating(long n) {

        String s = String.valueOf(n) +  String.valueOf(n * 2) +  String.valueOf(n * 3);

        if (s.length() != 9) return false;
        

        int[] freq = new int[10];

        for (char ch : s.toCharArray()) {
            int digit = ch - '0';

            if (digit == 0) return false;
            

            freq[digit]++;

            if (freq[digit] > 1) return false;
            
        }

        return true;
    }
}