# Count Subarrays with Equal Occurrences of Two

## Difficulty: Hard

## Platform: GeeksForGeeks

## Problem Link
[View Problem](https://www.geeksforgeeks.org/problems/sub-arrays-with-equal-number-of-occurences3901/1?source=explore)

## Solved On
24 Dec 2026 at 11:26 pm

<h2><a href="https://www.geeksforgeeks.org/problems/sub-arrays-with-equal-number-of-occurences3901/1?source=explore">Count Subarrays with Equal Occurrences of Two</a></h2><h3>Difficulty Level: Hard</h3><hr><p><span style="font-size: 18px;">Given an array <strong>arr[] </strong>and two integers say, <strong>x&nbsp;</strong>and <strong>y</strong>, find the number of subarrays in which the number of occurrences of <strong>x</strong> is equal to the number of occurrences of <strong>y</strong>.</span></p><p><span style="font-size: 18px;"><strong>Examples:</strong></span></p><pre><span style="font-size: 18px;"><strong>Input: </strong>arr[] = [1, 2, 1], x = 1, y = 2
<strong>Output:</strong> 2
<strong>Explanation: </strong>The possible subarrays have same equal number of occurrences of x and y are:
1) [1, 2], x and y have same occurrence(1).
2) [2, 1], x and y have same occurrence(1).<br></span></pre><pre><span style="font-size: 18px;"><strong>Input: </strong>arr[] = [1, 2, 1], x = 4, y = 6
<strong>Output:</strong> 6
<strong>Explanation: </strong>The possible subarrays have same equal number of occurrences of x and y are:
1) [1], x and y have same occurrence(0).
2) [2], x and y have same occurrence(0).
3) [1], x and y have same occurrence(0).
4) [1, 2], x and y have same occurrence(0).
5) [2, 1], x and y have same occurrence(0).
6) [1, 2, 1], x and y have same occurrence(0).<br></span></pre><pre><span style="font-size: 14pt;"><strong>Input: </strong>arr[] = [1, 2, 1], x = 1, y = 4
<strong>Output:</strong> 1
<strong>Explanation: </strong>The possible subarray have same equal number of occurrences of x and y is: [2], x and y have same occurrence(0)</span></pre>