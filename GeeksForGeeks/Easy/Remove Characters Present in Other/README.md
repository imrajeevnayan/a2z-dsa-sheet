# Remove Characters Present in Other

## Difficulty: Easy

## Platform: GeeksForGeeks

## Problem Link
[View Problem](https://www.geeksforgeeks.org/problems/remove-character3815/1?source=explore)

## Solved On
27 Dec 2026 at 11:02 pm

<h2><a href="https://www.geeksforgeeks.org/problems/remove-character3815/1?source=explore">Remove Characters Present in Other</a></h2><h3>Difficulty Level: Easy</h3><hr><p class="PDq2pG_selectionAnchorContainer" data-start="147" data-end="266"><span style="font-size: 14pt;">Given two strings <strong>s1 </strong>and <strong>s2</strong>, remove every character from s1 that is present in s2. Return the resulting string. </span><span style="font-size: 14pt;">Both strings contain only lowercase English letters, and |s1| &gt; |s2|.</span></p>
<p><span style="font-size: 18px;"><strong>Examples:</strong></span></p>
<pre><span style="font-size: 18px;"><strong>Input: </strong><span style="font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, Oxygen, Ubuntu, Cantarell, 'Open Sans', 'Helvetica Neue', sans-serif; white-space: normal;">s1 </span>= "computer", <span style="font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, Oxygen, Ubuntu, Cantarell, 'Open Sans', 'Helvetica Neue', sans-serif; white-space: normal;">s2 </span>= "cat"
<strong>Output:</strong> "ompuer"
<strong>Explanation: </strong>After removing characters(c, a, t) from string1 we get "ompuer"</span><span style="font-size: 18px;">.</span></pre>
<pre><span style="font-size: 18px;"><strong>Input: </strong><span style="font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, Oxygen, Ubuntu, Cantarell, 'Open Sans', 'Helvetica Neue', sans-serif; white-space: normal;">s1 </span>= "occurrence</span><span style="font-size: 18px;">", <span style="font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, Oxygen, Ubuntu, Cantarell, 'Open Sans', 'Helvetica Neue', sans-serif; white-space: normal;">s2&nbsp; =</span> "car"
<strong>Output:</strong> "ouene"
<strong>Explanation: </strong>After removing characters (c, a, r) from string1 we get "ouene"</span><span style="font-size: 18px;">.</span></pre>