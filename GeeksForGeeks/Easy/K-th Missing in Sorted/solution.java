class Solution {
    int KthMissingElement(int arr[], int k) {
        if (k <= 0) return -1;

        int n = arr.length;
        int total = arr[n - 1] - arr[0] - (n - 1);

        if (total < k) return -1;

        int low = 0, high = n - 1;

        while (low < high) {
            int mid = low + (high - low) / 2;
            int missing = arr[mid] - arr[0] - mid;

            if (missing < k) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return arr[0] + low + k - 1;
    }
}