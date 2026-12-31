/*
 * Platform: LeetCode
 * Problem: 703. Kth Largest Element in a Stream
 * URL: https://leetcode.com/problems/kth-largest-element-in-a-stream/
 * Language: Java
 * Difficulty: Easy
 * Topics: Uncategorized
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-31T10:30:08.273Z
 */

class KthLargest {

    private PriorityQueue<Integer> minHeap;
    private int k;

    public KthLargest(int k, int[] nums) {
        this.k = k;
        minHeap = new PriorityQueue<>();

        for (int num : nums) {
            minHeap.offer(num);

            if (minHeap.size() > k) {
                minHeap.poll();
            }
        }
    }

    public int add(int val) {
