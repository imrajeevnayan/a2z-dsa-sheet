import java.util.*;

class Solution {
    int[] bit;
    int n;

    void update(int i, int val) {
        while (i <= n) {
            bit[i] += val;
            i += i & -i;
        }
    }

    int find(int k) {
        int idx = 0;
        int step = Integer.highestOneBit(n);

        while (step > 0) {
            int next = idx + step;

            if (next <= n && bit[next] < k) {
                idx = next;
                k -= bit[next];
            }
            step >>= 1;
        }
        return idx + 1;
    }

    public ArrayList<Integer> rotation(int n) {
        this.n = n;
        bit = new int[n + 1];

        for (int i = 1; i <= n; i++)
            update(i, 1);

        int[] ans = new int[n];
        long pos = 0;

        for (int i = 1; i <= n; i++) {
            int remaining = n - i + 1;

            pos = (pos + i) % remaining;

            int idx = find((int) pos + 1);
            ans[idx - 1] = i;

            update(idx, -1);
        }

        ArrayList<Integer> result = new ArrayList<>();

        for (int x : ans)
            result.add(x);

        return result;
    }
}