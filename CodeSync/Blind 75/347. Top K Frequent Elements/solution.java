/*
 * Platform: LeetCode
 * Problem: 347. Top K Frequent Elements
 * URL: https://leetcode.com/problems/top-k-frequent-elements/
 * Language: Java
 * Difficulty: Medium
 * Topics: Uncategorized
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-27T17:03:28.117Z
 */

class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        // 1. Frequency Map banao 
        
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
        }

        // 2. Max-Heap banao (Zyada frequency wala upar rahega)

        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> map.get(b) - map.get(a));
        
        pq.addAll(map.keySet());

        // 3. Top K elements nikal lo
        int[] ans = new int[k];
        for (int i = 0; i < k; i++) {
            ans[i] = pq.poll();
        }
