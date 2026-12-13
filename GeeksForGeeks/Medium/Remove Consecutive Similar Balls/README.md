# Remove Consecutive Similar Balls

## Difficulty: Medium

## Platform: GeeksForGeeks

## Problem Link
[View Problem](https://www.geeksforgeeks.org/problems/remove-the-balls--170647/1?source=explore)

## Solved On
13 Dec 2026 at 09:25 pm

<h2><a href="https://www.geeksforgeeks.org/problems/remove-the-balls--170647/1?source=explore">Remove Consecutive Similar Balls</a></h2><h3>Difficulty Level: Medium</h3><hr><p data-start="103" data-end="184"><span style="font-size: 14pt;">Given two arrays <strong>color[]</strong> and <strong>radius[]</strong>, representing a sequence of balls:</span></p><p><span style="font-size: 14pt;"> </span></p><ul><li><span style="font-size: 14pt;">color[i] is the color of the i-th ball.</span></li><li><span style="font-size: 14pt;">radius[i] is the radius of the i-th ball.</span></li></ul><p><strong><span style="font-size: 14pt;"> </span></strong></p><p data-start="279" data-end="413"><span style="font-size: 14pt;">If two consecutive balls have the same color and radius, remove them both. Repeat this process until no more such pairs exist.</span></p><p class="" data-start="166" data-end="269"><span style="font-size: 14pt;"> </span></p><p data-start="415" data-end="484"><span style="font-size: 14pt;">Return the number of balls remaining after all possible removals.</span></p><p><span style="font-size: 18px;"><strong>Examples:</strong></span></p><pre><span style="font-size: 14pt;"><strong>Input</strong>: color[] = [2, 3, 5], radius[] = [3, 3, 5]
<strong>Output: </strong>3
<strong>Explanation</strong>: All the 3 balls have different colors and radius.</span></pre><pre><span style="font-size: 14pt;"><strong>Input: </strong>color[] = [2, 2, 5], radius[] = [3, 3, 5]<strong><br>Output:</strong> 1
<strong>Explanation</strong>: </span><span style="font-size: 18.6667px;">First ball and second ball have same color 2 and same radius 3. So, after removing only one ball is left. It cannot be removed from the array. Hence, the final array has length 1.</span><sup>&nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp; &nbsp;</sup></pre>