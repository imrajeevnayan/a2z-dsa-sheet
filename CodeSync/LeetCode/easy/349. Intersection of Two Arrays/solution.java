/*
 * Platform: LeetCode
 * Problem: 349. Intersection of Two Arrays
 * URL: https://leetcode.com/problems/intersection-of-two-arrays/description/?envType=problem-list-v2&envId=binary-search
 * Language: Java
 * Difficulty: Easy
 * Topics: Array, Hash Table, Two Pointers, Binary Search, Sorting
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-03T08:45:02.605Z
 */

class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        HashSet<Integer> set = new HashSet<>();
        // Add all elements of nums1 to set
        for (int num : nums1) {
            set.add(num);
        }
        
        List<Integer> resultList = new ArrayList<>();
        // Check nums2 elements
        for (int num : nums2) {
            if (set.contains(num)) {
                resultList.add(num);
                set.remove(num); // Remove taaki duplicate na aaye
            }
        }
        
        // Convert List to Array
        int[] result = new int[resultList.size()];
        for (int i = 0; i < resultList.size(); i++) {
            result[i] = resultList.get(i);
        }
        
        return result;
    }
}
