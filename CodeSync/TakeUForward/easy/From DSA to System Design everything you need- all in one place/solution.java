/*
 * Platform: TakeUForward
 * Problem: From DSA to System Design everything you need, all in one place.
 * URL: https://takeuforward.org/
 * Language: Java
 * Difficulty: Easy
 * Topics: From DSA to System Design everything you need, 61, 366+, 10 W 02 9, 10 W 03 0, 10 W 04 1, 10 W 05 2, 10 W 06 5
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2027-01-01T05:12:54.791Z
 */

class Solution {
    public boolean isSameTree(TreeNode p, TreeNode q) {
        if (p == null && q == null) return true;
        if (p == null || q == null) return false;

        if (p.data != q.data)  return false;
        
        return isSameTree(p.left, q.left) && isSameTree(p.right, q.right);
    }
}
