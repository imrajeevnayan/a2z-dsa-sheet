/*
 * Platform: LeetCode
 * Problem: 852. Peak Index in a Mountain Array
 * URL: https://leetcode.com/problems/peak-index-in-a-mountain-array/description/?envType=problem-list-v2&envId=binary-search
 * Language: Java
 * Difficulty: Medium
 * Topics: Array, Binary Search, Ternary Search
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-03T14:56:51.744Z
 */

class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int low=0,high=arr.length-1,ans=-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(arr[mid]>arr[mid+1]){
                ans=mid;
                high=mid-1;
            }
            else{
                low=mid+1;
            }
        }
     return ans;
    }
}
