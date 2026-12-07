
class Solution {
    public int findCheapestCost(int V, int[][] edges, int src, int dst, int k) {

        List<List<int[]>> adj = new ArrayList<>();

        for (int i = 0; i < V; i++) {
            adj.add(new ArrayList<>());
        }

        for (int[] e : edges) {
            adj.get(e[0]).add(new int[]{e[1], e[2]});
        }

        Queue<int[]> q = new LinkedList<>();
        q.offer(new int[]{src, 0, 0}); // node, cost, edges used

        int[] dist = new int[V];
        Arrays.fill(dist, Integer.MAX_VALUE);
        dist[src] = 0;

        while (!q.isEmpty()) {

            int[] curr = q.poll();

            int node = curr[0];
            int cost = curr[1];
            int stops = curr[2];

            if (stops > k + 1)
                continue;

            for (int[] nbr : adj.get(node)) {

                int next = nbr[0];
                int wt = nbr[1];

                if (cost + wt < dist[next] && stops <= k) {
                    dist[next] = cost + wt;
                    q.offer(new int[]{
                            next,
                            cost + wt,
                            stops + 1
                    });
                }
            }
        }

        return dist[dst] == Integer.MAX_VALUE ? -1 : dist[dst];
    }
}