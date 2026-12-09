class Solution {
    public int findMinCycle(ArrayList<ArrayList<ArrayList<Integer>>> adj) {

        int n = adj.size();
        int INF = (int) 1e9;

        int[][] dist = new int[n][n];
        int[][] graph = new int[n][n];

        for (int i = 0; i < n; i++) {
            Arrays.fill(dist[i], INF);
            Arrays.fill(graph[i], INF);
            dist[i][i] = 0;
        }

        for (int u = 0; u < n; u++) {

            for (ArrayList<Integer> edge : adj.get(u)) {

                int v = edge.get(0);
                int w = edge.get(1);

                graph[u][v] = Math.min(graph[u][v], w);
                dist[u][v] = Math.min(dist[u][v], w);
            }
        }

        int ans = INF;

        for (int k = 0; k < n; k++) {

            // Detect cycle involving vertex k
            for (int i = 0; i < k; i++) {
                for (int j = i + 1; j < k; j++) {

                    if (dist[i][j] != INF &&
                        graph[i][k] != INF &&
                        graph[k][j] != INF) {

                        ans = Math.min(
                                ans,
                                dist[i][j] +
                                graph[i][k] +
                                graph[k][j]
                        );
                    }
                }
            }

            // Floyd Warshall update
            for (int i = 0; i < n; i++) {
                for (int j = 0; j < n; j++) {

                    if (dist[i][k] != INF &&
                        dist[k][j] != INF) {

                        dist[i][j] = Math.min(
                                dist[i][j],
                                dist[i][k] + dist[k][j]
                        );
                    }
                }
            }
        }

        return ans;
    }
}