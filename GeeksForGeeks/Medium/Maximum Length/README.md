# Maximum Length

## Difficulty: Medium

## Platform: GeeksForGeeks

## Problem Link
[View Problem](https://www.geeksforgeeks.org/problems/maximum-length--170647/1?source=explore)

## Solved On
12 Dec 2026 at 03:42 pm

<h2><a href="https://www.geeksforgeeks.org/problems/maximum-length--170647/1?source=explore">Maximum Length</a></h2><h3>Difficulty Level: Medium</h3><hr><p class="PDq2pG_selectionAnchorContainer" data-start="233" data-end="457"><span style="font-size: 14pt;">Given the exact number of occurrences of characters <strong data-start="285" data-end="292">'a'</strong>, <strong data-start="294" data-end="301">'b'</strong>, and <strong data-start="307" data-end="314">'c'</strong>, find if it is possible to construct a string using all the given characters such that no three consecutive characters are the same. </span></p>
<p><span style="font-size: 14pt;"><strong><span style="font-family: Arial;">Examples:</span></strong></span></p>
<pre><span style="font-size: 14pt;"><span style="font-family: Arial;"><strong>Input</strong></span><span style="font-family: Arial;">: </span><span style="font-family: Arial;">a = 3, b = 3, c = 3</span><span style="font-family: Arial;"><strong>
Output:</strong></span><span style="font-family: Arial;">  true</span><span style="font-family: Arial;"><strong>
Explanation</strong></span><strong><span style="font-family: Arial;">: </span></strong><span style="font-family: Arial;"><span style="font-family: Arial;"><span style="font-size: 18.6667px;">One possible string is "abcabcabc", which uses all characters and contains no three consecutive identical characters.</span></span></span></span></pre>
<pre><span style="font-size: 14pt;"><span style="font-family: Arial;"><strong>Input: </strong></span><span style="font-family: Arial;">a = 11, b = 2, c = 2</span><span style="font-family: Arial;"><span style="font-family: Arial;"><span style="font-size: 18.6667px;"><strong>
Outp</strong></span></span><strong style="font-family: Arial; font-size: 14pt;">ut: </strong><span style="font-family: Arial; font-size: 14pt;">false</span><strong style="font-family: Arial; font-size: 14pt;"><br></strong></span><span style="font-family: Arial;"><strong>Explanation</strong></span><span style="font-family: Arial;"><strong>:</strong> </span><span style="font-family: Arial;"><span style="font-family: Arial;"><span style="font-size: 18.6667px;">The number of 'a' characters is too large to separate using the available 'b' and 'c' characters, so at least one occurrence of "aaa" is unavoidable.</span></span></span></span></pre>