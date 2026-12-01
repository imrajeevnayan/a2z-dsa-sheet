/*
 * Platform: LeetCode
 * Problem: 404. Sum of Left Leaves
 * URL: https://leetcode.com/problems/sum-of-left-leaves/description/?envType=problem-list-v2&envId=djtxhcwd
 * Language: Java
 * Difficulty: Easy
 * Topics: Tree, Depth-First Search, Breadth-First Search, Binary Tree
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-01T15:46:24.534Z
 */

class Solution {
    public int sumOfLeftLeaves(TreeNode root) {
        if(root==null)return 0;
        int sum=0;
        if(root.left!=null && root.left.left==null && root.left.right==null){
            sum+=root.left.val;
        }
        sum+=sumOfLeftLeaves(root.left);
        sum+=sumOfLeftLeaves(root.right);
        return sum;
    }
}
