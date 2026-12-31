class Solution {
    int minRow(int mat[][]) {
        int min = Integer.MAX_VALUE;
        int ans = 1;

        for (int i = 0; i < mat.length; i++) {
            int count = 0;

            for (int j = 0; j < mat[i].length; j++) {
                if (mat[i][j] == 1) count++;
            }

            if (count < min) {
                min = count;
                ans = i + 1;
            }
        }

        return ans;
    }
}