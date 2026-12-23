import java.util.*;

class Solution {
    public int longestEqualK(int[] arr, int k) {
        int n = arr.length;
        int left = 0, ans = 0;
        long sum = 0;

        Deque<Integer> dq = new ArrayDeque<>();

        for (int right = 0; right < n; right++) {

            // Current element ko window sum mein add karo
            sum += arr[right];

            // Chhote elements hatao, maximum front par rahega
            while (!dq.isEmpty() && arr[dq.peekLast()] <= arr[right]) {
                dq.pollLast();
            }

            dq.offerLast(right);

            // Agar operations k se zyada hain, window chhoti karo
            while ((long) arr[dq.peekFirst()] * (right - left + 1) - sum > k) {

                // Left element ko sum se hatao
                sum -= arr[left];

                // Agar maximum left par hai, deque se bhi hatao
                if (dq.peekFirst() == left) {
                    dq.pollFirst();
                }

                left++;
            }

            // Maximum valid subarray length update karo
            ans = Math.max(ans, right - left + 1);
        }

        return ans;
    }
}