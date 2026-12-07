class Solution {
    public int countOnes(int[] arr) {

        int n = arr.length;
        int low = 0, high = n - 1;
        int firstZero = n;

        while (low <= high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] == 0) {
                firstZero = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        return firstZero;
    }
}