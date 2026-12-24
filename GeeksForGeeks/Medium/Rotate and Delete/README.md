# Rotate and Delete

## Difficulty: Medium

## Platform: GeeksForGeeks

## Problem Link
[View Problem](https://www.geeksforgeeks.org/problems/rotate-and-delete-1587115621/1?source=explore)

## Solved On
24 Dec 2026 at 11:23 pm

<h2><a href="https://www.geeksforgeeks.org/problems/rotate-and-delete-1587115621/1?source=explore">Rotate and Delete</a></h2><h3>Difficulty Level: Medium</h3><hr><p><span style="font-size: 14pt;">Given an array <strong><strong>arr[]</strong></strong> of integers, assume <strong><strong>sz </strong></strong>to be the initial size of the array. </span></p><p><span style="font-size: 14pt;">Perform the following operations exactly sz/2 times. In the kth operation, where 1 &lt;= k &lt;= sz/2:</span></p><ul><li><span style="font-size: 18px;">Right-rotate the array clockwise by 1.</span></li><li><span style="font-size: 18px;">Delete the <span style="color: #273239; font-family: Nunito, sans-serif; letter-spacing: 0.162px; background-color: #ffffff;">(n– k + 1)</span><span style="box-sizing: border-box; margin: 0px; padding: 0px; border: 0px; font-size: 13.5px; vertical-align: baseline; line-height: 0; position: relative; top: -0.5em; color: #273239; font-family: Nunito, sans-serif; letter-spacing: 0.162px; background-color: #ffffff;">th</span>&nbsp;element from the beginning.</span></li></ul><p><span style="font-size: 18px;">Return the first element of the remaining array.</span></p><p><span style="font-size: 18px;"><strong>Note: </strong>Here, n denotes the current array size and decreases after each deletion.</span></p><p><span style="font-size: 18px;"><strong>Examples:</strong></span></p><pre><span style="font-size: 18px;"><strong>Input: </strong>arr<strong> = </strong>[1, 2, 3, 4, 5, 6]</span>
<span style="font-size: 18px;"><strong>Output: </strong>3</span>
<span style="font-size: 18px;"><strong>Explanation: </strong>After the first operation, the array becomes [6, 1, 2, 3, 4]. After the second operation, it becomes [4, 6, 1, 3]. After the third operation, it becomes [3, 6, 1]. Therefore, the first element is 3.</span></pre><pre><span style="font-size: 14pt;"><strong>Input: </strong>arr<strong> = </strong>[1, 2, 3, 4]
<strong>Output: </strong>2
<strong>Explanation:</strong> After the first right rotation, the array becomes [4, 1, 2, 3]. Delete the last element, 3, resulting in [4, 1, 2]. After the second right rotation, the array becomes [2, 4, 1]. Delete the second element, 4, resulting in [2, 1]. Therefore, the first element is 2.</span></pre>