class Solution {

    private boolean isSafe(int node, int color,
                           ArrayList<ArrayList<Integer>> adj,
                           int[] colors) {

        for (int neighbor : adj.get(node)) {
            if (colors[neighbor] == color) {
                return false;
            }
        }

        return true;
    }

    private boolean solve(int node,
                          ArrayList<ArrayList<Integer>> adj,
                          int m,
                          int[] colors) {

        if (node == adj.size()) {
            return true;
        }

        for (int color = 1; color <= m; color++) {

            if (isSafe(node, color, adj, colors)) {

                colors[node] = color;

                if (solve(node + 1, adj, m, colors)) {
                    return true;
                }

                colors[node] = 0; // backtrack
            }
        }

        return false;
    }

    public boolean graphColoring(ArrayList<ArrayList<Integer>> adj, int m) {

        int n = adj.size();
        int[] colors = new int[n];

        return solve(0, adj, m, colors);
    }
}