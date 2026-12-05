/*
 * Platform: InterviewBit
 * Problem: 3 Sum
 * URL: https://www.interviewbit.com/problems/3-sum/
 * Language: Java
 * Difficulty: Medium
 * Topics: Programming, Two Pointers, Description, Discussion, Submissions, Hints, Counting Subarrays! 52 Minutes Medium Asked in:, Counting Subarrays! Medium
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-05T09:33:01.008Z
 */

int right = n - 1;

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
