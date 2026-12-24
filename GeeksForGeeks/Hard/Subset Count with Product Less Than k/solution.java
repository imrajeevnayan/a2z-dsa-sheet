class Solution {
    public int numOfSubsets(int[] arr, int k) {
        int n = arr.length;
        int mid = n / 2;

        ArrayList<Long> left = new ArrayList<>();
        ArrayList<Long> right = new ArrayList<>();

        generate(arr, 0, mid, 1L, k, left);
        generate(arr, mid, n, 1L, k, right);

        Collections.sort(right);

        long count = 0;

        for (long x : left) {
            long limit = k / x;

            int low = 0, high = right.size();

            while (low < high) {
                int m = low + (high - low) / 2;

                if (right.get(m) <= limit)
                    low = m + 1;
                else
                    high = m;
            }

            count += low;
        }

        return (int) (count - 1);
    }

    void generate(int[] arr, int i, int end, long product,
                  int k, ArrayList<Long> list) {
        if (product > k) return;

        if (i == end) {
            list.add(product);
            return;
        }

        generate(arr, i + 1, end, product, k, list);

        if (product <= k / arr[i]) {
            generate(arr, i + 1, end, product * arr[i], k, list);
        }
    }
}