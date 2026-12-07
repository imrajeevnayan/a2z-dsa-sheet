# Search in Sorted Matrix

## Difficulty: Medium

## Platform: GeeksForGeeks

## Problem Link
[View Problem](https://www.geeksforgeeks.org/problems/search-in-a-matrix-1587115621/1?source=explore)

## Solved On
07 Dec 2026 at 05:39 pm

<h2><a href="https://www.geeksforgeeks.org/problems/search-in-a-matrix-1587115621/1?source=explore">Search in Sorted Matrix</a></h2><h3>Difficulty Level: Medium</h3><hr><p><span style="font-size: 14pt;">Given a strictly sorted 2D matrix<strong> mat[][] </strong>and<strong>&nbsp;</strong>a number&nbsp;<strong>x.</strong> Find whether the number <strong>x</strong> is present in the matrix or not. In a strictly sorted matrix, each row is sorted in strictly increasing order, and&nbsp;the first element of the <strong>i</strong><sup>th</sup>&nbsp;row (<strong>i</strong>!=0) is greater than the last element of the (<strong>i-1</strong>)<sup>th&nbsp;</sup>row.</span><br style="font-size: 18px;"><br><span style="font-size: 14pt;"><strong>Examples:</strong></span></p><pre><span style="font-size: 14pt;"><strong>Input</strong>: mat[][] = [[1, 5, 9], [14, 20, 21], [30, 34, 43]], x = 14
<strong>Output</strong>: true
<strong>Explanation</strong>: 14 is present in the matrix, so output is true.
</span></pre><pre><span style="font-size: 14pt;"><strong>Input</strong>: mat[][] = [[1, 5, 9, 11], [14, 20, 21, 26], [30, 34, 43, 50]], x = 42<br><strong>Output</strong>: false
<strong>Explanation</strong>: 42 is not present in the matrix.<br></span></pre><pre><span style="font-size: 14pt;"><strong>Input</strong>: mat[][] = [[87, 96, 99], [101, 103, 111]], x = 101</span><br><span style="font-size: 14pt;"><strong>Output</strong>: true
<strong>Explanation</strong>: 101 is present in the matrix.</span></pre>