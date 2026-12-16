# Height of Spiral Tree

## Difficulty: Easy

## Platform: GeeksForGeeks

## Problem Link
[View Problem](https://www.geeksforgeeks.org/problems/height-of-spiral-tree/1?source=explore)

## Solved On
17 Dec 2026 at 12:53 am

<h2><a href="https://www.geeksforgeeks.org/problems/height-of-spiral-tree/1?source=explore">Height of Spiral Tree</a></h2><h3>Difficulty Level: Easy</h3><hr><p><span style="font-size: 14pt;">Given the <strong>root</strong> of a special Binary Tree whose leaf nodes are connected to form a circular doubly linked list, find the height of the tree. The height of a binary tree is the number of edges present in the longest path from the root node to any leaf node.</span></p>
<p><span style="font-size: 18px;"><strong>Examples:</strong></span></p>
<pre><span style="font-size: 18px;"><strong>Input: </strong>root = [1, 2, 3, 4, 5, N, 6]<strong><br><img src="https://media.geeksforgeeks.org/img-practice/prod/addEditProblem/880972/Web/Other/blobid0_1732865147.png" width="343" height="291"><br></strong></span><span style="font-size: 18px;"><strong>Output: </strong>2<strong>
Explanation: </strong></span><span style="font-size: 18px;">The longest path from root to a leaf is 1 -&gt; 2 -&gt; 4, which has 2 edges.</span>
</pre>
<pre><span style="font-size: 18px;"><strong>Input: </strong>root = [1, 2, 3]<strong><br></strong><img src="https://media.geeksforgeeks.org/img-practice/prod/addEditProblem/880972/Web/Other/blobid0_1732863453.png" alt="" width="329" height="281"><strong>
Output: </strong>1<br><strong>Explanation: </strong></span><span style="font-size: 18px;">The longest path from root to a leaf is 1 -&gt; 2, which has 1 edge.</span></pre>
<p><span style="font-size: 18px;"><strong>Constraints:</strong><br>1 &lt;= number of nodes &lt;= 10<sup>6<br></sup>1 &lt;= node -&gt; data &lt;= 10<sup>5</sup></span></p>