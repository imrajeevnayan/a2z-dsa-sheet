import java.util.*;

class Solution {
    ArrayList<Integer> intersection(int[] a, int[] b) {
        ArrayList<Integer> ans = new ArrayList<>();
        int i = 0, j = 0;

        while (i < a.length && j < b.length) {

            if (a[i] < b[j]) {
                // Chhota element skip karo
                i++;

            } else if (a[i] > b[j]) {
                // Chhota element skip karo
                j++;

            } else {
                // Common element mila, duplicate avoid karo
                if (ans.isEmpty() || ans.get(ans.size() - 1) != a[i]) {
                    ans.add(a[i]);
                }

                // Dono pointers aage badhao
                i++;
                j++;
            }
        }

        return ans;
    }
}