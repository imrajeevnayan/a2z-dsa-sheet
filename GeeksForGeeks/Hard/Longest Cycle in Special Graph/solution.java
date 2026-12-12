class Solution {
    int ans = -1;

    public int longestCycle(ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();

        boolean[] visited = new boolean[n];
        int[] pathIndex = new int[n];

        for (int i = 0; i < n; i++) {
            if (!visited[i]) {
                dfs(i, adj, visited, pathIndex, 0);
            }
        }

        return ans;
    }

    private void dfs(int node, ArrayList<ArrayList<Integer>> adj,
                     boolean[] visited, int[] pathIndex, int depth) {

        visited[node] = true;
        pathIndex[node] = depth;

        if (adj.get(node).size() > 0) {
            int next = adj.get(node).get(0);

            if (!visited[next]) {
                dfs(next, adj, visited, pathIndex, depth + 1);
            } 
            else if (pathIndex[next] != -1) {
                // cycle found
                ans = Math.max(ans, depth - pathIndex[next] + 1);
            }
        }

        // remove from current DFS path
        pathIndex[node] = -1;
    }
}