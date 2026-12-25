/*
 * Platform: LeetCode
 * Problem: 33. Search in Rotated Sorted Array
 * URL: https://leetcode.com/problems/search-in-rotated-sorted-array/
 * Language: Java
 * Difficulty: Medium
 * Topics: Uncategorized
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-25T03:23:04.484Z
 */

class Solution {
    public int search(int[] nums, int target) {
        int low=0,high=nums.length-1,ans=-1;
        while(low<=high){
            int mid=low+(high-low)/2;
            if(nums[mid]==target) return mid;
             // Left half is sorted
            if(nums[low]<=nums[mid]){
                if(nums[low]<=target && target<nums[mid]) high=mid-1;
                else low=mid+1;
            }
            //right half is sorted
            else{
                if (nums[mid] < target && target <= nums[high]) low = mid + 1;
                 else  high = mid - 1;
                 
            }
        }
        return ans;
    }
}
