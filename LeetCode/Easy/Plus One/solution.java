class Solution {
    public int[] plusOne(int[] digits) {
        int n = digits.length;

        // Last digit se start karenge
        for (int i = n - 1; i >= 0; i--) {

            // Agar digit 9 se chhota hai, toh 1 add karke return
            if (digits[i] < 9) {
                digits[i]++;
                return digits;
            }

            // Agar digit 9 hai, toh 0 karo aur carry aage jayega
            digits[i] = 0;
        }

        // Agar saare digits 9 the, toh ek extra size ka array banao
        int[] ans = new int[n + 1];

        // Pehla digit 1 hoga, baaki automatically 0 honge
        ans[0] = 1;

        return ans;
    }
}