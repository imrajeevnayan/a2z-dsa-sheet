/*
 * Platform: InterviewBit
 * Problem: Subarrays with distinct integers!
 * URL: https://www.interviewbit.com/problems/subarrays-with-distinct-integers/
 * Language: Java
 * Difficulty: Medium
 * Topics: Programming, Two Pointers, Description, Discussion, Submissions, Hints, Counting Subarrays! 52 Minutes Medium Asked in:, Merge Two Sorted Lists II Medium
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-05T09:39:47.700Z
 */

if (freq[num] == 0)
                distinct++;

            freq[num]++;

            while (distinct > k) {

                int leftNum = A.get(left);

                freq[leftNum]--;

                if (freq[leftNum] == 0)
                    distinct--;

                left++;
            }

            ans += (right - left + 1);
        }

        return ans;
    }
}
            int num = A.get(right);
