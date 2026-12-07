class Solution {
    public int minimumBuckets(String hamsters) {
        char[] arr = hamsters.toCharArray();
        int buckets = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] != 'H')  continue;
        
            // Already fed by a bucket on the left
            if (i > 0 && arr[i - 1] == 'B') continue;
            

            // Prefer placing bucket on the right
            if (i + 1 < arr.length && arr[i + 1] == '.') {
                arr[i + 1] = 'B';
                buckets++;
            }
            // Otherwise place on the left
            else if (i > 0 && arr[i - 1] == '.') {
                arr[i - 1] = 'B';
                buckets++;
            }
            // No place for a bucket
            else {
                return -1;
            }
        }

        return buckets;
    }
}