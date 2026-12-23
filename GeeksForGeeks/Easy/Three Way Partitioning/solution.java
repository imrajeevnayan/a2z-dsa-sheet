class Solution {
    public void threeWayPartition(int arr[], int a, int b) {
        int low = 0, mid = 0, high = arr.length - 1;

        while (mid <= high) {

            if (arr[mid] < a) {
                // Chhote elements ko starting mein bhejo
                int temp = arr[low];
                arr[low] = arr[mid];
                arr[mid] = temp;

                low++;
                mid++;

            } else if (arr[mid] > b) {
                // Bade elements ko end mein bhejo
                int temp = arr[mid];
                arr[mid] = arr[high];
                arr[high] = temp;

                high--;

            } else {
                // Range [a, b] mein hai toh aage badho
                mid++;
            }
        }
    }
}