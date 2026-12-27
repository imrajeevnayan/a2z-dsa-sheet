/*
 * Platform: LeetCode
 * Problem: 349. Intersection of Two Arrays
 * URL: https://leetcode.com/problems/intersection-of-two-arrays/
 * Language: Java
 * Difficulty: Easy
 * Topics: Uncategorized
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-27T16:59:07.434Z
 */

class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> set1= new HashSet<>();
        Set<Integer> resultSet= new HashSet<>();
        for(int num:nums1)set1.add(num);
        for(int num:nums2){
            if(set1.contains(num)) resultSet.add(num);
        }
        int[] result=new int[resultSet.size()];
        int idx=0;
        for(int num :resultSet) result[idx++]=num;

        return result;
    }
}
