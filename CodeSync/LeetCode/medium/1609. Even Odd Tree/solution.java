/*
 * Platform: LeetCode
 * Problem: 1609. Even Odd Tree
 * URL: https://leetcode.com/problems/even-odd-tree/
 * Language: Java
 * Difficulty: Medium
 * Topics: Tree, Breadth-First Search, Binary Tree
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-14T18:54:24.136Z
 */

class Solution {
    public boolean isEvenOddTree(TreeNode root) {
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        int level = 0;

        while (!queue.isEmpty()) {
            int size = queue.size();

            int prev = (level % 2 == 0) ? Integer.MIN_VALUE : Integer.MAX_VALUE;

            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();

                // Check value condition
                if (level % 2 == 0) {
                    // Even level: values must be odd and increasing
                    if (node.val % 2 == 0 || node.val <= prev) {
                        return false;
                    }
