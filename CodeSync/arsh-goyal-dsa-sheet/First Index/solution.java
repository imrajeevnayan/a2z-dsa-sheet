/*
 * Platform: InterviewBit
 * Problem: First Index
 * URL: https://www.interviewbit.com/problems/first-index/
 * Language: Java
 * Difficulty: Easy
 * Topics: Programming, Binary Search, Description, Discussion, Submissions, Hints, Request X Chocolates 38 Minutes Easy Asked in:, 60.3%
 * Runtime: N/A
 * Memory: N/A
 * Synced: 2026-12-02T09:20:31.981Z
 */

arr[i][1] = i;        // original index
        }

        Arrays.sort(arr, (a, b) -> Integer.compare(b[0], a[0]));

        int[] prefixMin = new int[n];
        prefixMin[0] = arr[0][1];

        for (int i = 1; i < n; i++) {
            prefixMin[i] = Math.min(prefixMin[i - 1], arr[i][1]);
        }

        ArrayList<Integer> ans = new ArrayList<>();

        for (int x : B) {

            int l = 0, r = n - 1;
            int pos = -1;

            while (l <= r) {
                int mid = l + (r - l) / 2;

                if (arr[mid][0] >= x) {
                    pos = mid;
                    l = mid + 1;
                } else {
                    r = mid - 1;
                }
            }

            if (pos == -1) {
                ans.add(-1);
            } else {
                ans.add(prefixMin[pos]);
            }
        }

        return ans;
    }
}
