# Count Unique Vowel Strings

## Difficulty: Medium

## Platform: GeeksForGeeks

## Problem Link
[View Problem](https://www.geeksforgeeks.org/problems/count-unique-vowel-strings/1?source=explore)

## Solved On
18 Dec 2026 at 04:03 pm

<h2><a href="https://www.geeksforgeeks.org/problems/count-unique-vowel-strings/1?source=explore">Count Unique Vowel Strings</a></h2><h3>Difficulty Level: Medium</h3><hr><p><span style="font-size: 18.6667px;">You are given a lowercase string <strong>s</strong>, find the total distinct strings that can be formed using the following rules:</span></p>
<ul>
<li><span style="font-size: 18.6667px;">Identify all<strong> </strong>unique<strong> </strong>vowels (a, e, i, o, u) present in the string.</span></li>
<li><span style="font-size: 18.6667px;">For each distinct vowel, choose exactly one of its occurrences from s. If a vowel appears multiple times, each occurrence represents a unique selection choice.</span></li>
<li><span style="font-size: 18.6667px;">Generate all possible permutations<strong> </strong>of the selected vowels. Each unique arrangement counts as a distinct string.</span></li>
</ul>
<p><span style="font-size: 18.6667px;">Return the total number of such distinct<strong> </strong>strings.</span></p>
<p><span style="font-size: 14pt;"><strong>Examples:</strong></span></p>
<pre><span style="font-size: 14pt;"><strong>Input: </strong>s<strong> </strong>=<strong> </strong>"aeiou"<strong><br>Output: </strong>120<strong><br>Explanation: </strong></span><span style="font-size: 18.6667px;">Each vowel appears once, so different strings are 5! = 120.</span></pre>
<pre><span style="font-size: 14pt;"><strong>Input: </strong>s<strong> </strong>= "ae"<strong><br>Output: </strong>2<strong><br>Explanation: </strong>Different strings are "ae" and "ea"</span></pre>
<pre><span style="font-size: 14pt;"><strong>Input:</strong> s = "aacidf"<br><strong>Output: </strong>4 <br></span><strong><span style="font-size: 14pt; font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, Oxygen, Ubuntu, Cantarell, 'Open Sans', 'Helvetica Neue', sans-serif;">Explanation:</span></strong> <span style="font-size: 14pt;">Vowels in s are 'a' and 'i', Pick each 'a' with an 'i' and make two arrangements of all pairs "ai", "ia", "ai", "ia".</span></pre>
<p><span style="font-size: 14pt;"><span style="font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, Oxygen, Ubuntu, Cantarell, 'Open Sans', 'Helvetica Neue', sans-serif;"><strong>Constraints:<br></strong></span></span><span style="font-size: 14pt;"><span style="font-family: -apple-system, BlinkMacSystemFont, 'Segoe UI', Roboto, Oxygen, Ubuntu, Cantarell, 'Open Sans', 'Helvetica Neue', sans-serif;">1 ≤ s.size() ≤ 100</span></span></p>