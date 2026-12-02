/*
 * Platform: InterviewBit
 * Problem: Painter's Partition Problem
 * URL: https://www.interviewbit.com/problems/painters-partition-problem/
 * Language: Java
 * Difficulty: Medium
 * Topics: Programming, Binary Search, Description, Discussion, Submissions, Hints, First Index 20 Minutes Very Easy Asked in:, Request X Chocolates 38 Minutes Easy Asked in:
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-02T09:18:42.086Z
 */

long low = 0;
        long high = 0;

        for (int len : C) {
            low = Math.max(low, len);
            high += len;
        }

        long ans = high;

        while (low <= high) {

            long mid = low + (high - low) / 2;

            if (canPaint(C, A, mid)) {
                ans = mid;
                high = mid - 1;
            } else {
                low = mid + 1;
            }
        }

        long MOD = 10000003L;

        return (int)((ans % MOD) * (B % MOD) % MOD);
    }
}
