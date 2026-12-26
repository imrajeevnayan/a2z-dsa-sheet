/*
 * Platform: TakeUForward
 * Problem: Still up, Rajeev nayan?
 * URL: https://takeuforward.org/dashboard
 * Language: Java
 * Difficulty: Medium
 * Topics: PREP, ADDITIONAL, MY SPACE, Dashboard, Prephub, DSA, SQL, Quantitative
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-26T18:30:15.217Z
 */

class Solution {
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null && q == null) return true;
        if (p == null || q == null) return false;

        if (p.data != q.data)  return false;
        
        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }
}
