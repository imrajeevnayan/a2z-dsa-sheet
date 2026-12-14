/*
 * Platform: LeetCode
 * Problem: 1609. Even Odd Tree
 * URL: https://leetcode.com/problems/even-odd-tree/
 * Language: Go
 * Difficulty: Medium
 * Topics: Tree, Breadth-First Search, Binary Tree
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-14T18:54:22.214Z
 */

Input: root = [1,10,4,3,null,7,9,12,8,6,null,null,2]
Output: true
Explanation: The node values on each level are:
Level 0: [1]
Level 1: [10,4]
Level 2: [3,7,9]
Level 3: [12,8,6,2]
Since levels 0 and 2 are all odd and increasing and levels 1 and 3 are all even and decreasing, the tree is Even-Odd.
