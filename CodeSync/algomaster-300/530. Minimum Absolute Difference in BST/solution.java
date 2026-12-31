/*
 * Platform: LeetCode
 * Problem: 530. Minimum Absolute Difference in BST
 * URL: https://leetcode.com/problems/minimum-absolute-difference-in-bst/
 * Language: Java
 * Difficulty: Easy
 * Topics: Uncategorized
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-31T10:36:52.137Z
 */

class Solution {
    int prev = -1;
    int min = Integer.MAX_VALUE;

    public int getMinimumDifference(TreeNode root) {
        inorder(root);
        return min;
    }

    void inorder(TreeNode root) {
        if (root == null) return;
        inorder(root.left);

        if (prev != -1)  min = Math.min(min, root.val - prev);
        prev = root.val;
        inorder(root.right);
    }
}
