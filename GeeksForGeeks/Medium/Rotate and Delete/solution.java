class Solution {
    public static int rotateDelete(ArrayList<Integer> arr) {
        int n = arr.size();

        for (int k = 1; k <= n / 2; k++) {
            int last = arr.remove(arr.size() - 1);
            arr.add(0, last);

            int index = arr.size() - k;
            arr.remove(index);
        }

        return arr.get(0);
    }
}