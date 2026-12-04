# Directed Graph Cycle

## Difficulty: Medium

## Platform: GeeksForGeeks

## Problem Link
[View Problem](https://www.geeksforgeeks.org/problems/detect-cycle-in-a-directed-graph/1)

## Solved On
04 Dec 2026 at 10:50 am

<h2><a href="https://www.geeksforgeeks.org/problems/detect-cycle-in-a-directed-graph/1">Directed Graph Cycle</a></h2><h3>Difficulty Level: Medium</h3><hr><p><span style="font-size: 18.6667px;">Given a directed graph with <strong>V</strong> vertices, numbered from 0 to V - 1, represented by an adjacency list <strong>adj[][]</strong>, where adj[u] contains all vertices reachable from vertex u through a directed edge, check whether the graph contains a cycle.</span></p><p><span style="font-size: 18.6667px;">Return true if cycle exists, otherwise; return false.</span></p><p><span style="font-size: 14pt;"><strong>Note: </strong>The graph may have multiple connected components. Self-loops are allowed, but repeated edges are not allowed.</span></p><p><span style="font-size: 18px;"><strong>Examples:</strong></span></p><pre><span style="font-size: 18px;"><strong>Input: </strong></span><span style="font-size: 18px;">adj[][] = [[1], [2], [0, 3], []]</span>

<span style="font-size: 18px;"><img src="https://media.geeksforgeeks.org/img-practice/prod/addEditProblem/700218/Web/Other/blobid0_1761112751.jpg" width="238" height="222"></span>

<span style="font-size: 18px;"><strong>Output:</strong> true
<strong>Explanation</strong>: The diagram clearly shows a cycle 0 -&gt; 1 -&gt; 2 -&gt; 0.</span></pre><pre><span style="font-size: 18px;"><strong style="font-size: 18px;">Input:</strong><span style="font-size: 18px;"> </span><span style="font-size: 18px;">adj[][] = [[1, 2], [2], [3], []]</span><strong style="font-size: 18px;"><br></strong></span>
<img src="https://media.geeksforgeeks.org/img-practice/prod/addEditProblem/700218/Web/Other/blobid1_1761112778.jpg" width="244" height="216"><br><span style="font-size: 18px;"><strong>Output:</strong> false
<strong>Explanation</strong>: The graph does not contain any cycle.</span></pre>