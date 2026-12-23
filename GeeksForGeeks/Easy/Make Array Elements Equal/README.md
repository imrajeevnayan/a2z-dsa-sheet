# Make Array Elements Equal

## Difficulty: Easy

## Platform: GeeksForGeeks

## Problem Link
[View Problem](https://www.geeksforgeeks.org/problems/make-array-elements-equal--170647/1?source=explore)

## Solved On
23 Dec 2026 at 11:37 pm

<h2><a href="https://www.geeksforgeeks.org/problems/make-array-elements-equal--170647/1?source=explore">Make Array Elements Equal</a></h2><h3>Difficulty Level: Easy</h3><hr><p><span style="font-size: 14pt;">Given an integer n, consider an array arr[] having n elements where arr[i] = 2*i + 1 (0-indexed). </span><span style="font-size: 14pt;">You are allowed to perform the following operation any number of times: </span></p><ul><li><span style="font-size: 14pt;">Select two indices i and j, then increase arr[i] by 1 and decrease arr[j] by 1.</span></li></ul><p><span style="font-size: 14pt;">Return the minimum number of operations required to make all elements of the array equal.</span></p><p><strong><span style="font-size: 14pt;">Examples:</span></strong></p><pre><span style="font-size: 14pt;"><strong>Input:</strong> n = 3</span><br><span style="font-size: 14pt;"><strong>Output:</strong> 2</span><br><span style="font-size: 14pt;"><strong>Explanation:</strong> Initially the array is [1, 3, 5]. Performing the operation once on indices 0 and 2 gives [2, 3, 4]. Performing it once more on indices 0 and 2 gives [3, 3, 3]. The minimum number of operations required is 2.</span></pre><pre><span style="font-size: 14pt;"><strong>Input:</strong> n = 2</span><br><span style="font-size: 14pt;"><strong>Output:</strong> 1</span><br><span style="font-size: 14pt;"><strong>Explanation:</strong> The array is initially [1, 3]. After one operation, the array becomes [2, 2]. The minimum number of operations required is 1.</span></pre>