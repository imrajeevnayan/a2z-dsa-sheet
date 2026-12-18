# Find and Replace in String

## Difficulty: Medium

## Platform: GeeksForGeeks

## Problem Link
[View Problem](https://www.geeksforgeeks.org/problems/find-an-replace-in-string/1?source=explore)

## Solved On
18 Dec 2026 at 04:06 pm

<h2><a href="https://www.geeksforgeeks.org/problems/find-an-replace-in-string/1?source=explore">Find and Replace in String</a></h2><h3>Difficulty Level: Medium</h3><hr><p><span style="font-size: 18px;">Given a string<strong> s</strong>, an integer array <strong>idx[]</strong>, and two string arrays <strong>src[]</strong> and <strong>tar[]</strong>, consider the following operations on <strong>s</strong>.</span></p><ul><li><span style="font-size: 18px;">If the substring of <strong>s</strong> starting at index</span><strong style="font-size: 18px;"> </strong><span style="font-size: 18px;"><strong>idx[i]</strong><span style="font-size: 18px;">&nbsp;</span> matches <strong>src[i]</strong> replace it with </span><strong><span style="font-size: 18px;">tar[i]</span></strong><span style="font-size: 18px;">, otherwise, leave s unchanged. </span></li><li><span style="font-size: 18px;">These replacements need to be done in one go, no replacements should overlap or performed one after the other.</span></li></ul><p><span style="font-size: 18px;">Return the string after all valid replacements have been applied simultaneously.</span></p><p><span style="font-size: 18px;"><strong>Examples :</strong></span></p><pre><span style="font-size: 18px;"><strong>Input</strong>: s = "gforks", idx[] = [0, 4], src[] = ["g", "ks"], tar[] = ["geeks", "geeks"]
<strong>Output</strong>: geeksforgeeks
<strong>Explanation</strong>: "g" starts at index 0, so, it's replaced by "geeks". <br>Similarly, "ks" starts at index 4, and is replaced by "geeks".</span>
</pre><pre><span style="font-size: 18px;"><strong>Input</strong>: s = "gforks", idx[] = [0, 3], src[] = ["g", "ss"], tar[] = ["geeks", "geeks"]
<strong>Output</strong>: geeksforks
<strong>Explanation</strong>: "g" starts at index 0, so, it's replaced by "geeks".<br>"ss" doesn't start at index 3 in original s<strong>, </strong>so it's not replaced.</span></pre>