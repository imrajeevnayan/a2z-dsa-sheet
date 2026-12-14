/*
 * Platform: LeetCode
 * Problem: 1448. Count Good Nodes in Binary Tree
 * URL: https://leetcode.com/problems/count-good-nodes-in-binary-tree/
 * Language: Java
 * Difficulty: Medium
 * Topics: Tree, Depth-First Search, Breadth-First Search, Binary Tree
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-14T12:31:56.402Z
 */

class Solution {
    public int goodNodes(TreeNode root) {
        return dfs(root, Integer.MIN_VALUE);
    }

    private int dfs(TreeNode node, int maxSoFar) {
        if (node == null) {
            return 0;
        }

        int count = 0;

        if (node.val >= maxSoFar) {
            count = 1;
        }

        maxSoFar = Math.max(maxSoFar, node.val);

        count += dfs(node.left, maxSoFar);
        count += dfs(node.right, maxSoFar);
