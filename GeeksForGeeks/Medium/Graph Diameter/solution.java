class Solution {

    public int diameter(ArrayList<ArrayList<Integer>> adj) {
        int farthest = bfs(0, adj)[0];

        int[] result = bfs(farthest, adj);

        return result[1];
    }

    private int[] bfs(int start, ArrayList<ArrayList<Integer>> adj) {
        int n = adj.size();

        Queue<Integer> q = new LinkedList<>();
        boolean[] visited = new boolean[n];
        int[] dist = new int[n];

        q.offer(start);
        visited[start] = true;

        int farthestNode = start;

        while (!q.isEmpty()) {
            int node = q.poll();

            for (int nei : adj.get(node)) {
                if (!visited[nei]) {
                    visited[nei] = true;
                    dist[nei] = dist[node] + 1;
                    q.offer(nei);

                    if (dist[nei] > dist[farthestNode]) {
                        farthestNode = nei;
                    }
                }
            }
        }

        return new int[]{farthestNode, dist[farthestNode]};
    }
}