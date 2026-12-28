class Solution {
    public int subarrayRanges(int[] arr) {
        int n = arr.length;
        long maxSum = 0, minSum = 0;
        Stack<Integer> st = new Stack<>();

        for (int i = 0; i <= n; i++) {
            while (!st.isEmpty() &&
                   (i == n || arr[st.peek()] < arr[i])) {
                int mid = st.pop();
                int left = st.isEmpty() ? -1 : st.peek();
                maxSum += (long) arr[mid] * (mid - left) * (i - mid);
            }
            if (i < n) st.push(i);
        }

        st.clear();

        for (int i = 0; i <= n; i++) {
            while (!st.isEmpty() &&
                   (i == n || arr[st.peek()] > arr[i])) {
                int mid = st.pop();
                int left = st.isEmpty() ? -1 : st.peek();
                minSum += (long) arr[mid] * (mid - left) * (i - mid);
            }
            if (i < n) st.push(i);
        }

        return (int) (maxSum - minSum);
    }
}