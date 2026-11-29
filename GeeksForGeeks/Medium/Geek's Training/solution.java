class Solution {
    public int maximumPoints(int mat[][]) {

        int n = mat.length;

        int[] prev = new int[3];

        prev[0] = mat[0][0];
        prev[1] = mat[0][1];
        prev[2] = mat[0][2];

        for (int day = 1; day < n; day++) {

            int[] curr = new int[3];

            curr[0] = mat[day][0] + Math.max(prev[1], prev[2]);
            curr[1] = mat[day][1] + Math.max(prev[0], prev[2]);
            curr[2] = mat[day][2] + Math.max(prev[0], prev[1]);

            prev = curr;
        }

        return Math.max(prev[0], Math.max(prev[1], prev[2]));
    }
}