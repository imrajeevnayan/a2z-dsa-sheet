/*
 * Platform: InterviewBit
 * Problem: XOR-ing the Subarrays!
 * URL: https://www.interviewbit.com/problems/xor-ing-the-subarrays/
 * Language: Java
 * Difficulty: Medium
 * Topics: Programming, Bit Manipulation, Description, Discussion, Submissions, Hints, OR equal XOR 19 Minutes Very Easy Asked in:, Maximize matrix XOR 23 Minutes Easy Asked in:
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-04T04:57:30.837Z
 */

public class Solution {
    public int solve(ArrayList<Integer> A) {

        int n = A.size();

        if (n % 2 == 0) {
            return 0;
        }

        int ans = 0;

        for (int i = 0; i < n; i += 2) {
            ans ^= A.get(i);
        }

        return ans;
    }
}
