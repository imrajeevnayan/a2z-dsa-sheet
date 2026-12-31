# Row with Minimum 1s

## Difficulty: Easy

## Platform: GeeksForGeeks

## Problem Link
[View Problem](https://www.geeksforgeeks.org/problems/row-with-minimum-number-of-1s5430/1?source=explore)

## Solved On
31 Dec 2026 at 09:57 pm

<h2><a href="https://www.geeksforgeeks.org/problems/row-with-minimum-number-of-1s5430/1?source=explore">Row with Minimum 1s</a></h2><h3>Difficulty Level: Easy</h3><hr><p><span style="font-size: 18px;">Given a 2D binary matrix(1-based indexed) <strong>mat[][]</strong>, find the row that contains the minimum number of 1's. I</span><span style="font-size: 18px;">f two or more rows contain the minimum number of 1's, the answer is the lowest of those indices.</span></p><p><strong><span style="font-size: 18px;">Examples :</span></strong></p><pre><span style="font-size: 18px;"><strong>Input: </strong>mat[][] = [[1, 1, 1, 1], [1, 1, 0, 0], [0, 0, 1, 1], [1, 1, 1, 1]]
<strong>Output: </strong>2
<strong>Explanation: </strong>Rows 2 and 3 contain the minimum number of 1's (2 each). Since, row 2 is less than row 3. Thus, the answer is 2.</span></pre><pre><span style="font-size: 18px;"><strong>Input: </strong>mat[][] = [[0, 0, 0], [0, 0, 0], [0, 0, 0]]
<strong>Output: </strong>1
<strong>Explanation: </strong>All the rows contain the same number of 1's (0 each). Among them, index 1 is the smallest, so the answer is 1.</span></pre>