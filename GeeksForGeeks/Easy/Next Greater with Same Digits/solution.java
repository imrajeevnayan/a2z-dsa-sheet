class Solution {
    public int findNext(int n) {

        char[] arr = String.valueOf(n).toCharArray();
        int len = arr.length;

        // Step 1: Find pivot
        int i = len - 2;

        while (i >= 0 && arr[i] >= arr[i + 1]) {
            i--;
        }

        // No greater permutation exists
        if (i < 0) return -1;
        
        // Step 2: Find smallest greater element on right
        int j = len - 1;

        while (arr[j] <= arr[i])  j--;
        

        // Swap
        char temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;

        // Step 3: Reverse suffix
        int left = i + 1;
        int right = len - 1;

        while (left < right) {
            temp = arr[left];
            arr[left] = arr[right];
            arr[right] = temp;

            left++;
            right--;
        }

        return Integer.parseInt(new String(arr));
    }
}