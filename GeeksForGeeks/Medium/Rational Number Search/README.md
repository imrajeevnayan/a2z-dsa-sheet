# Rational Number Search

## Difficulty: Medium

## Platform: GeeksForGeeks

## Problem Link
[View Problem](https://www.geeksforgeeks.org/problems/find-rational-number/1?source=explore)

## Solved On
07 Dec 2026 at 05:48 pm

<h2><a href="https://www.geeksforgeeks.org/problems/find-rational-number/1?source=explore">Rational Number Search</a></h2><h3>Difficulty Level: Medium</h3><hr><p data-start="127" data-end="294"><span style="font-size: 18.6667px;">Given two arrays a[] and b[] of the same size, both sorted in non-decreasing order. The pair (a[i], b[i]) represents a numerator and denominator at index i and</span><span style="font-size: 18.6667px;">&nbsp;given a target numerator p and a target denominator q. Find the first index i such that a[i] == p and b[i] == q. If no such index exists, return -1.</span></p><p data-start="127" data-end="294"><span style="font-size: 18.6667px;"><strong>Note:</strong> Pairs are compared exactly on numerator and denominator, not by decimal or fractional value. For example, (2, 4) does not match (1, 2).</span></p><p data-start="184" data-end="347"><span style="font-size: 14pt;"><strong>Examples:</strong><br></span></p><pre data-start="184" data-end="347"><strong><span style="font-size: 14pt;">Input: </span></strong><span style="font-size: 14pt;">a[] = [1, 2, 3, 13], b[] = [2, 2, 3, 5], p = 2, q = 2</span><strong><span style="font-size: 14pt;"><br>Output:</span><span style="font-size: 14pt;"> </span></strong><span style="font-size: 14pt;">1</span><span style="font-size: 14pt;"><span style="font-size: 14pt;"><strong><br>Explanation: </strong></span><span style="font-size: 18.6667px;">The pair at index 1 is (2, 2), which matches (p, q) = (2, 2). Hence, the first occurrence index is 1.</span></span></pre><pre data-start="184" data-end="347"><span style="font-size: 14pt;"><span style="font-size: 18.6667px;"><strong>Input: </strong>a[] = [1, 2, 4, 6], b[] = [2, 4, 8, 10], p = 1, q = 2<strong>
Output: </strong>0<strong>
Explanation: </strong>The pair at index 0 is (1, 2), which matches (p, q) = (1, 2). Hence, the first occurrence index is 0.</span></span></pre><pre data-start="184" data-end="347"><span style="font-size: 18.6667px;"><strong>Input: </strong>a[] = [1, 2, 3, 13], b[] = [2, 2, 3, 5], p = 5, q = 1<strong>
Output: </strong>-1<strong>
Explanation: </strong>No index has the pair (5, 1), so the answer is -1.</span></pre>