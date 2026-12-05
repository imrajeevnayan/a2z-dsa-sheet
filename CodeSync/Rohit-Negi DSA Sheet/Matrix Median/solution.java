/*
 * Platform: InterviewBit
 * Problem: Matrix Median
 * URL: https://www.interviewbit.com/problems/matrix-median/
 * Language: Java
 * Difficulty: Medium
 * Topics: Programming, Binary Search, Description, Discussion, Submissions, Hints, Request X Chocolates 38 Minutes Easy Asked in:, Maximize the Matrix 47 Minutes Medium Asked in:
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-05T09:27:11.331Z
 */

private int upperBound(ArrayList<Integer> row, int target) {

    }
        return ans;

        }
            }
                low = mid + 1;
            } else {
                high = mid - 1;
                ans = mid;
            if (count > desired) {

                count += upperBound(row, mid);
            } 
            for (ArrayList<Integer> row : A) {
            int count = 0;


            int mid = low + (high - low) / 2;

        while (low <= high) {

        int ans = low;  
 
        int desired = (n * m) / 2;

        }
            high = Math.max(high, A.get(i).get(m - 1));

        int low = 0;
        int high = row.size() - 1;

        int ans = row.size();

        while (low <= high) {

            int mid = low + (high - low) / 2;

            if (row.get(mid) > target) {
                ans = mid;
