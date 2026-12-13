class Solution {
    public int findLength(int[] color, int[] radius) {
        Stack<int[]> st = new Stack<>();

        for (int i = 0; i < color.length; i++) {
            if (!st.isEmpty() &&
                st.peek()[0] == color[i] &&
                st.peek()[1] == radius[i]) {

                st.pop(); // remove both matching balls
            } else {
                st.push(new int[]{color[i], radius[i]});
            }
        }

        return st.size();
    }
}