# Count Strings

## Difficulty: Easy

## Platform: GeeksForGeeks

## Problem Link
[View Problem](https://www.geeksforgeeks.org/problems/count-of-strings-that-can-be-formed-using-a-b-and-c-under-given-constraints1135/1?source=explore)

## Solved On
27 Dec 2026 at 11:05 pm

<h2><a href="https://www.geeksforgeeks.org/problems/count-of-strings-that-can-be-formed-using-a-b-and-c-under-given-constraints1135/1?source=explore">Count Strings</a></h2><h3>Difficulty Level: Easy</h3><hr><p><span style="font-size: 18px;">Given a length <strong>n</strong>, count the number of strings of length <strong>n</strong> that can be made using <strong>a</strong>, <strong>b</strong> and <strong>c</strong> with at-most one <strong>b</strong> and two <strong>c</strong>&nbsp;allowed.</span></p><p><strong><span style="font-size: 18px;">Examples:</span></strong></p><pre><span style="font-size: 18px;"><strong>Input:</strong> n = 1</span>
<span style="font-size: 18px;"><strong>Output:</strong> 3
<strong>Explanation:</strong> Possible strings are: "a", "b" and "c"</span>
</pre><pre><span style="font-size: 18px;"><strong>Input:</strong> n = 3
<strong>Output:</strong> 19
<strong>Explanation:</strong> <br>Number of strings with 3 occurrences of a: 1
2-a and 1-b: 3
2-a and 1-c: 3
1-a, 1-b and 1-c: 6
1-a and 2-c: 3
1-b and 2-c: 3
So, total number of strings of length 3
is 1 + 3 + 3 + 6 + 3 + 3 = 19
</span></pre>