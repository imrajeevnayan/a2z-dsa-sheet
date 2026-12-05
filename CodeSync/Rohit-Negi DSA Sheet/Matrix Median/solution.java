/*
 * Platform: InterviewBit
 * Problem: Matrix Median
 * URL: https://www.interviewbit.com/problems/matrix-median/
 * Language: Java
 * Difficulty: Medium
 * Topics: Programming, Binary Search, Description, Discussion, Submissions, Hints, Request X Chocolates 38 Minutes Easy Asked in:, Maximize the Matrix 47 Minutes Medium Asked in:
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-05T09:22:48.618Z
 */

}
        return ans;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

    private int upperBound(ArrayList<Integer> row, int target) {

        int low = 0;
        int high = row.size() - 1;

        int ans = row.size();

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (row.get(mid) > target) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }
        int ans = low;  

        while (low <= high) {

            int mid = low + (high - low) / 2;

            int count = 0;

            for (ArrayList<Integer> row : A) {
                count += upperBound(row, mid);
            } 

            if (count > desired) {
                ans = mid;
