/*
 * Platform: InterviewBit
 * Problem: Number of 1 Bits
 * URL: https://www.interviewbit.com/problems/number-of-1-bits/
 * Language: Java
 * Difficulty: Easy
 * Topics: Programming, Bit Manipulation, Description, Discussion, Submissions, Hints, OR equal XOR 19 Minutes Very Easy Asked in:, Maximize matrix XOR 23 Minutes Easy Asked in:
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-09T04:32:47.838Z
 */

public class Solution {
    public int numSetBits(long a) {
        int count=0;
        while(a !=0){
            a=a & (a-1);
            count++;
        }
        return count;
    }
}
