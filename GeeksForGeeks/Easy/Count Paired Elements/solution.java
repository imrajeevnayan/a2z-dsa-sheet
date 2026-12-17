class Solution {
    public int getTwinCount(int[] arr) {
        int[] freq = new int[100001];
        int count = 0;

        for (int num : arr) freq[num]++;
        

        for (int f : freq) {
            count += (f / 2) * 2;
        }
        return count;
    }
}