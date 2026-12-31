
class Solution {
    public void sortExceptK(int[] arr, int k) {
        int n = arr.length;
        int fixed = arr[k];

        int[] temp = new int[n - 1];
        int j = 0;

        for (int i = 0; i < n; i++) {
            if (i != k) temp[j++] = arr[i];
        }

        Arrays.sort(temp);
        j = 0;

        for (int i = 0; i < n; i++) {
            if (i != k) arr[i] = temp[j++];
        }
    }
}