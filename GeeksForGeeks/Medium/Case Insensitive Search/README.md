# Case Insensitive Search

## Difficulty: Medium

## Platform: GeeksForGeeks

## Problem Link
[View Problem](https://www.geeksforgeeks.org/problems/case-insensitive-search/1?source=explore)

## Solved On
18 Dec 2026 at 04:04 pm

<h2><a href="https://www.geeksforgeeks.org/problems/case-insensitive-search/1?source=explore">Case Insensitive Search</a></h2><h3>Difficulty Level: Medium</h3><hr><p><span style="font-size: 14pt;">Given two strings, one is a text string&nbsp;<strong>txt</strong>&nbsp;and the other is a pattern string&nbsp;<strong>pat</strong>. Print the indexes of all the occurrences of the pattern string in the text string, ignoring the letter case (uppercase and lowercase characters are considered same)</span><span style="font-size: 14pt;">. Use</span><span style="font-size: 14pt;">&nbsp;0-based</span><span style="font-size: 14pt;">&nbsp;indexing while returning the indices.&nbsp;</span></p><p><span style="font-size: 14pt;"><strong>Note:&nbsp;</strong>Return an empty list in case of no occurrences of pattern.<br></span></p><p><span style="font-size: 14pt;"><strong>Examples :</strong></span></p><pre><span style="font-size: 18.6667px;"><strong>Input: </strong>txt = "aBcAb", pat = "aB"<strong>
Output: </strong>[0, 3]<strong>
Explanation: </strong>The string "ab" can match with any of the following strings: "ab", "Ab", "aB" and "AB". So, pat occurs twice in txt, first occurrence starts from index 0 and second from index 3.</span></pre><pre><span style="font-size: 18.6667px;"><strong>Input: </strong>txt = "aAAa", pat = "Aa"<strong>
Output: </strong>[0, 1, 2]<strong>
Explanation: </strong>The string "Aa" can match with any of the following strings: "aa", "aA", "Aa" and "AA". So, pat occurs thrice in txt, first occurrence starts from index 0, second from index 2 and third from index 3.</span></pre><pre><span style="font-size: 18.6667px;"><strong>Input: </strong>txt = "abba", pat = "aC"<strong>
Output:</strong> []<strong>
Explanation:</strong> There is no occurrence of "aC" in "abba".</span></pre>