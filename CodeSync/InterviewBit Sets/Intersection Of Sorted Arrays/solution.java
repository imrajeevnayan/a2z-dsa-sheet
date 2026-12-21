/*
 * Platform: InterviewBit
 * Problem: Intersection Of Sorted Arrays
 * URL: https://www.interviewbit.com/problems/intersection-of-sorted-arrays/
 * Language: Java
 * Difficulty: Easy
 * Topics: Programming, Two Pointers, Description, Discussion, Submissions, Hints, 56.5%
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-21T17:24:35.227Z
 */

HashMap<Integer, Integer> map = new HashMap<>();
        ArrayList<Integer> ans = new ArrayList<>();

        for (int num : A)
            map.put(num, map.getOrDefault(num, 0) + 1);

        for (int num : B) {
            if (map.getOrDefault(num, 0) > 0) {
                ans.add(num);
                map.put(num, map.get(num) - 1);
            }
        }

        return ans;
    }
}
