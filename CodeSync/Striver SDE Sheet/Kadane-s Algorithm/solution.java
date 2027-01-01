/*
 * Platform: TakeUForward
 * Problem: Kadane's Algorithm
 * URL: https://takeuforward.org/practice/dsa/majority-element-ii
 * Language: Java
 * Difficulty: Medium
 * Topics: Prep, Additional, My Space, Dashboard, Prephub, DSA, SQL, Quantitative
 * Runtime: 0.756 ms
 * Memory: N/A
 * Synced: 2027-01-01T05:16:44.091Z
 */

class Solution {
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null && q == null) return true;
        if (p == null || q == null) return false;

        if (p.data != q.data)  return false;
        
        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }
}
