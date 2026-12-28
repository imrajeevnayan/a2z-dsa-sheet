/*
 * Platform: LeetCode
 * Problem: 11
 * URL: https://leetcode.com/problems/all-elements-in-two-binary-search-trees/submissions/2226423773/?envType=problem-list-v2&envId=djtxhcwd
 * Language: Java
 * Difficulty: Unknown
 * Topics: Uncategorized
 * Runtime: 18 ms
 * Memory: 49.29 MB
 * Synced: 2026-12-28T07:11:31.776Z
 */

class Solution {
    public List<Integer> getAllElements(TreeNode root1, TreeNode root2) {
        List<Integer> ans = new ArrayList<>();

        inorder(root1, ans);
        inorder(root2, ans);

        Collections.sort(ans);
        return ans;
    }

    private void inorder(TreeNode root, List<Integer> ans) {
        if (root == null) return;

        inorder(root.left, ans);
        ans.add(root.val);
        inorder(root.right, ans);
    }
}
