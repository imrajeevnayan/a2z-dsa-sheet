/*
 * Platform: InterviewBit
 * Problem: Subarrays with distinct integers!
 * URL: https://www.interviewbit.com/problems/subarrays-with-distinct-integers/
 * Language: Java
 * Difficulty: Medium
 * Topics: Programming, Two Pointers, Description, Discussion, Submissions, Hints, Counting Subarrays! 52 Minutes Medium Asked in:, Merge Two Sorted Lists II Medium
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-05T09:39:58.571Z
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
            int num = A.get(right);

        for (int right = 0; right < n; right++) {

        int ans = 0;

        int distinct = 0;

        int left = 0;

        int[] freq = new int[n + 1];

        int n = A.size();
        if (k < 0) return 0;
    private int atMost(ArrayList<Integer> A, int k) {
    public int solve(ArrayList<Integer> A, int B) {
        return atMost(A, B) - atMost(A, B - 1);
    }


        
        return ans;
