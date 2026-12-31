/*
 * Platform: LeetCode
 * Problem: -
 * URL: https://leetcode.com/problems/sum-of-left-leaves/submissions/2228577972/?envType=problem-list-v2&envId=djtxhcwd
 * Language: Java
 * Difficulty: Unknown
 * Topics: Uncategorized
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-31T10:24:55.244Z
 */

1class Solution {
2    public int sumOfLeftLeaves(TreeNode root) {
3        if (root == null) return 0;
4
5        int sum = 0;
6
7        if (root.left != null) {
8            if (root.left.left == null && root.left.right == null)
9                sum += root.left.val;
10            else
11                sum += sumOfLeftLeaves(root.left);
12        }
13
14        sum += sumOfLeftLeaves(root.right);
15
16        return sum;
17    }
18}
