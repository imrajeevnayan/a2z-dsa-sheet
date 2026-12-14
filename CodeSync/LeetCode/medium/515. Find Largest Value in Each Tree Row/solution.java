/*
 * Platform: LeetCode
 * Problem: 515. Find Largest Value in Each Tree Row
 * URL: https://leetcode.com/problems/find-largest-value-in-each-tree-row/
 * Language: Java
 * Difficulty: Medium
 * Topics: Tree, Depth-First Search, Breadth-First Search, Binary Tree
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-14T12:29:47.640Z
 */

class Solution {
    public List<Integer> largestValues(TreeNode root) {
        List<Integer> result = new ArrayList<>();

        if (root == null) return result;
        
        Queue<TreeNode> queue = new LinkedList<>();
        queue.offer(root);

        while (!queue.isEmpty()) {
            int size = queue.size();
            int max = Integer.MIN_VALUE;

            for (int i = 0; i < size; i++) {
                TreeNode node = queue.poll();

                max = Math.max(max, node.val);

                if (node.left != null)  queue.offer(node.left);
                
                if (node.right != null) queue.offer(node.right);
