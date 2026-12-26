/*
 * Platform: InterviewBit
 * Problem: At most Two Occurrences!
 * URL: https://www.interviewbit.com/problems/at-most-two-occurrences/
 * Language: Java
 * Difficulty: Easy
 * Topics: Programming, Two Pointers, Description, Discussion, Submissions, Hints, Excel Column Title Easy, Solutions Thread in Discussions
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-26T17:59:48.080Z
 */

public class Solution {
    public int solve(ArrayList<Integer> A) {
        int n = A.size();
        HashMap<Integer, Integer> map = new HashMap<>();

        int bad = 0, right = 0, ans = n;

        for (int x : A) {
            int count = map.getOrDefault(x, 0) + 1;
            map.put(x, count);
            if (count == 3) bad++;
        }

        for (int left = 0; left < n; left++) {
            while (bad > 0 && right < n) {
                int x = A.get(right++);
                int count = map.get(x);
                if (count == 3) bad--;
                map.put(x, count - 1);
            }

            if (bad == 0) {
                ans = Math.min(ans, right - left);
            }

            if (right == left) {
                int x = A.get(right++);
                map.put(x, map.get(x) - 1);
            }

            int x = A.get(left);
            int count = map.get(x) + 1;
            map.put(x, count);
            if (count == 3) bad++;
        }

        return ans;
    }
}
