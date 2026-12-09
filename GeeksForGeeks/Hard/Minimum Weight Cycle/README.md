# Minimum Weight Cycle

## Difficulty: Hard

## Platform: GeeksForGeeks

## Problem Link
[View Problem](https://www.geeksforgeeks.org/problems/minimum-weight-cycle/1)

## Solved On
09 Dec 2026 at 10:24 am

<h2><a href="https://www.geeksforgeeks.org/problems/minimum-weight-cycle/1">Minimum Weight Cycle</a></h2><h3>Difficulty Level: Hard</h3><hr><p><span style="font-size: 18.6667px;">Given an undirected and weighted graph represented by an adjacency list </span><strong style="font-size: 18.6667px;">adj[][][]</strong><span style="font-size: 18.6667px;">, where adj[u] contains pairs [v, w] representing an edge between vertices </span><strong style="font-size: 18.6667px;">u</strong><span style="font-size: 18.6667px;"> and </span><strong style="font-size: 18.6667px;">v</strong><span style="font-size: 18.6667px;"> with weight </span><strong style="font-size: 18.6667px;">w</strong><span style="font-size: 18.6667px;">.</span></p><p><span style="font-size: 18.6667px;">Find the minimum weight cycle in the graph and return its total weight.</span></p><p><span style="font-size: 14pt;"><strong>Note: </strong>The graph is guaranteed to contain at least one cycle.</span></p><p><span style="font-size: 18px;"><strong>Examples:</strong></span></p><pre><span style="font-size: 18px;"><strong style="font-size: 18px;">Input:</strong><span style="font-size: 18px;"> adj[][][] = [[[1, 2], [4, 3]], [[0, 2], [2, 2], [3, 1], [4, 1]], [[1, 2], [3, 4]], [[1, 1], [2, 4]], [[1, 1], [0, 3]]]<br><img src="https://media.geeksforgeeks.org/img-practice/prod/addEditProblem/893268/Web/Other/blobid6_1744811506.jpg" width="369" height="233"><br></span><strong style="font-size: 18px;">Output: </strong><span style="font-size: 18px;">6
</span><strong style="font-size: 18px;">Explanation:</strong><span style="font-size: 18px;"> <br><img src="https://media.geeksforgeeks.org/img-practice/prod/addEditProblem/893268/Web/Other/blobid7_1744811516.jpg" width="365" height="231"></span></span><br><span style="font-size: 18px;">Minimum-weighted cycle is  0 -&gt; 1 -&gt; 4 -&gt; 0 with a total weight of 6(2 + 1 + 3).</span></pre><pre><span style="font-size: 18px;"><strong>Input: </strong></span><span style="font-size: 18px;">adj[][][] = [[[1, 3], [4, 1]], [[0, 3], [2, 2], [4, 2], [3, 1]], [[1, 2], [3, 3]], [[1, 1], [4, 2], [2, 3]], [[0, 1], [1, 2], [3, 2]]]</span>
<strong><span style="font-size: 18px;"><img src="https://media.geeksforgeeks.org/img-practice/prod/addEditProblem/893268/Web/Other/blobid4_1744804067.jpg" width="268" height="285"><br>Output: </span></strong><span style="font-size: 18px;">5</span><span style="font-size: 18px;">
<strong style="font-size: 18px;">Explanation: <br><img src="https://media.geeksforgeeks.org/img-practice/prod/addEditProblem/893268/Web/Other/blobid8_1744811585.jpg" width="264" height="280"><br></strong><span style="font-size: 18px;">Minimum-weighted cycle is  1 -&gt; 3 -&gt; 4 -&gt; 1 with a total weight of 5(1 + 2 + 2).</span></span>
</pre>