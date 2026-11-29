class Solution {
    public int minEdges(ArrayList<ArrayList<Integer>> adj, int u, int v) {

        int n = adj.size();

        int[] dist = new int[n];
        Arrays.fill(dist, -1);

        Queue<Integer> q = new LinkedList<>();
        q.offer(u);
        dist[u] = 0;

        while (!q.isEmpty()) {

            int node = q.poll();

            if (node == v)
                return dist[node];

            for (int nei : adj.get(node)) {

                if (dist[nei] == -1) {
                    dist[nei] = dist[node] + 1;
                    q.offer(nei);
                }
            }
        }

        return -1;
    }
}