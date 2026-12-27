# Remaining String

## Difficulty: Easy

## Platform: GeeksForGeeks

## Problem Link
[View Problem](https://www.geeksforgeeks.org/problems/remaining-string3515/1?source=explore)

## Solved On
27 Dec 2026 at 11:00 pm

<h2><a href="https://www.geeksforgeeks.org/problems/remaining-string3515/1?source=explore">Remaining String</a></h2><h3>Difficulty Level: Easy</h3><hr><p><span style="font-size: 18px;">Given a string <strong>s</strong> without spaces (both lowercase and uppercase) , a character <strong>ch </strong>and an integer <strong>count. </strong>Your task is to return the substring that remains after the character <strong>ch </strong>has appeared count number of times.<br><strong>Note:&nbsp;</strong> Assume upper case and lower case alphabets are different. “”(Empty string) should be returned if it is not possible, or the remaining substring is empty.<br></span></p><p><span style="font-size: 18px;"><strong>Examples:</strong></span></p><pre><span style="font-size: 18px;"><strong>Input: </strong>s = "Thisisdemostring", ch = 'i', count = 3
<strong>Output:</strong> ng
<strong>Explanation: </strong>The remaining substring of s after the 3rd occurrence of 'i' is "ng", hence the output is ng.</span></pre><pre><span style="font-size: 18px;"><strong>Input: </strong>s = "Thisisdemostri", ch = 'i', count = 3
<strong>Output: </strong>""
<strong>Explanation:</strong> The 3rd occurence of 'i' is at the last index. In this case the remaining substring is empty, hence we return empty string.</span></pre><pre><span style="font-size: 18px;"><strong>Input: </strong>s = "abcd", ch = 'x', count = 2
<strong>Output: </strong>""
<strong>Explanation:</strong> The character x is not present in the string, hence we return empty string.</span></pre>