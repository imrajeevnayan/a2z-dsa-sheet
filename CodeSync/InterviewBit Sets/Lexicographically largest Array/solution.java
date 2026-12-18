/*
 * Platform: InterviewBit
 * Problem: Lexicographically largest Array
 * URL: https://www.interviewbit.com/problems/lexicographically-largest-array/
 * Language: Java
 * Difficulty: Easy
 * Topics: Programming, Two Pointers, Description, Discussion, Submissions, Hints, Merge Two Sorted Lists II Medium, Solutions Thread in Discussions
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-18T07:08:38.538Z
 */

public class Solution {
    public ArrayList<Integer> solve(ArrayList<Integer> A) {
        ArrayList<Integer> ans = new ArrayList<>();

        int n = A.size();
        int i = 0, j = n - 1;

        while (i < j && A.get(i) > A.get(j)) {
            ans.add(A.get(i));
            i++;
        }

        while (j >= i) {
            ans.add(A.get(j));
            j--;
        }

        return ans;
    }
}
