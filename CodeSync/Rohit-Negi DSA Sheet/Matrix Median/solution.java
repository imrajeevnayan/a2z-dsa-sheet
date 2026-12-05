/*
 * Platform: InterviewBit
 * Problem: Matrix Median
 * URL: https://www.interviewbit.com/problems/matrix-median/
 * Language: Java
 * Difficulty: Medium
 * Topics: Programming, Binary Search, Description, Discussion, Submissions, Hints, Request X Chocolates 38 Minutes Easy Asked in:, Maximize the Matrix 47 Minutes Medium Asked in:
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-05T09:14:38.264Z
 */

return ans;
    }
        }

            }
                low = mid + 1;
            } else {
                high = mid - 1;
                ans = mid;
            if (count > desired) {

            } 
                count += upperBound(row, mid);
            for (ArrayList<Integer> row : A) {
            int count = 0;


            int mid = low + (high - low) / 2;

        int ans = low;

        while (low <= high) {

        int desired = (n * m) / 2;

            high = Math.max(high, A.get(i).get(m - 1));
        }
        for (int i = 0; i < n; i++) {
            low = Math.min(low, A.get(i).get(0));
        // Find minimum and maximum element in matrix

        int high = Integer.MIN_VALUE;
        int low = Integer.MAX_VALUE;

        int m = A.get(0).size();
        int n = A.size();

    public int findMedian(ArrayList<ArrayList<Integer>> A) {

    private int upperBound(ArrayList<Integer> row, int target) {
