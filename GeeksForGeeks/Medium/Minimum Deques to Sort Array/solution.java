import java.util.*;

class Solution {
    public int minDeques(int[] arr) {
        int n = arr.length;
        int[] sorted = arr.clone();
        Arrays.sort(sorted);

        HashMap<Integer, Integer> map = new HashMap<>();

        for (int i = 0; i < n; i++) {
            map.put(arr[i], i);
        }

        int ans = 0;

        for (int i = 0; i < n; i++) {
            boolean left = i > 0 &&
                map.get(sorted[i - 1]) < map.get(sorted[i]);

            boolean right = i < n - 1 &&
                map.get(sorted[i + 1]) < map.get(sorted[i]);

            if (!left && !right) ans++;
        }

        return ans;
    }
}