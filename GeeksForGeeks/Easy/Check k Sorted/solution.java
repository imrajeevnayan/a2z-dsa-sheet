
class Solution {
    public boolean isKSortedArray(int[] arr, int k) {
        int n = arr.length;
        int[] sorted = arr.clone();

        Arrays.sort(sorted);

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            map.put(sorted[i], i);
        }

        for (int i = 0; i < n; i++) {
            if (Math.abs(i - map.get(arr[i])) > k) {
                return false;
            }
        }

        return true;
    }
}