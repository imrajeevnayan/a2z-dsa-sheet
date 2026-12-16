/*
 * Platform: LeetCode
 * Problem: 241. Different Ways to Add Parentheses
 * URL: https://leetcode.com/problems/different-ways-to-add-parentheses/
 * Language: Java
 * Difficulty: Medium
 * Topics: Math, String, Dynamic Programming, Recursion, Memoization, Bracket Sequences
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-16T15:39:10.098Z
 */

class Solution {
    private Map<String, List<Integer>> memo = new HashMap<>();

    public List<Integer> diffWaysToCompute(String expression) {
        if (memo.containsKey(expression)) {
            return memo.get(expression);
        }

        List<Integer> result = new ArrayList<>();

        for (int i = 0; i < expression.length(); i++) {
            char ch = expression.charAt(i);

            if (ch == '+' || ch == '-' || ch == '*') {
                List<Integer> left =
                        diffWaysToCompute(expression.substring(0, i));
                List<Integer> right =
                        diffWaysToCompute(expression.substring(i + 1));

                for (int l : left) {
                    for (int r : right) {
