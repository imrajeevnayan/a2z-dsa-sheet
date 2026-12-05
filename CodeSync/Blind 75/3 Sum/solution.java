/*
 * Platform: InterviewBit
 * Problem: 3 Sum
 * URL: https://www.interviewbit.com/problems/3-sum/
 * Language: Java
 * Difficulty: Medium
 * Topics: Programming, Two Pointers, Description, Discussion, Submissions, Hints, Counting Subarrays! 52 Minutes Medium Asked in:, 26.3%
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-05T09:31:11.305Z
 */

public class Solution {
    public int threeSumClosest(ArrayList<Integer> A, int B) {
        Collections.sort(A);

        int n = A.size();

        int closestSum = A.get(0) + A.get(1) + A.get(2);

        for (int i = 0; i < n - 2; i++) {

            int left = i + 1;
        right = n - 1;

            while (left < right) {

                int sum = A.get(i) + A.get(left) + A.get(right);

                if (Math.abs(B - sum) < Math.abs(B - closestSum)) {
                    closestSum = sum;
                }

                if (sum == B) {
                    return sum;
                } else if (sum < B) {
                    left++;
                } else {
                    right--;
                }
            }
        }

        return closestSum;
    }
}
