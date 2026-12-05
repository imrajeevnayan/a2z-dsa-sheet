class Solution {

    public int countSCC(ArrayList<ArrayList<Integer>> adj) {

        int V = adj.size();

        Stack<Integer> stack = new Stack<>();
        boolean[] vis = new boolean[V];

        // Step 1: Fill stack according to finish time
        for (int i = 0; i < V; i++) {
            if (!vis[i]) {
                dfs1(i, adj, vis, stack);
            }
        }

        // Step 2: Reverse graph
        ArrayList<ArrayList<Integer>> transpose = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            transpose.add(new ArrayList<>());
        }

        for (int u = 0; u < V; u++) {
            for (int v : adj.get(u)) {
                transpose.get(v).add(u);
            }
        }

        Arrays.fill(vis, false);

        int sccCount = 0;

        // Step 3: DFS on transpose graph
        while (!stack.isEmpty()) {

            int node = stack.pop();

            if (!vis[node]) {
                dfs2(node, transpose, vis);
                sccCount++;
            }
        }

        return sccCount;
    }

    private void dfs1(int node,
                      ArrayList<ArrayList<Integer>> adj,
                      boolean[] vis,
                      Stack<Integer> stack) {

        vis[node] = true;

        for (int nei : adj.get(node)) {
            if (!vis[nei]) {
                dfs1(nei, adj, vis, stack);
            }
        }

        stack.push(node);
    }

    private void dfs2(int node,
                      ArrayList<ArrayList<Integer>> transpose,
                      boolean[] vis) {

        vis[node] = true;

        for (int nei : transpose.get(node)) {
            if (!vis[nei]) {
                dfs2(nei, transpose, vis);
            }
        }
    }
}