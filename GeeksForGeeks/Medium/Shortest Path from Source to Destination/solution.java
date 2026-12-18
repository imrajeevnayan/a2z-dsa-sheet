import java.util.*;

class Solution {
    public ArrayList<Integer> shortestPath(
            ArrayList<ArrayList<ArrayList<Integer>>> adj,
            int src, int dest) {

        int n = adj.size();
        long[] dist = new long[n + 1];
        Arrays.fill(dist, Long.MAX_VALUE);

        PriorityQueue<long[]> pq =
            new PriorityQueue<>((a, b) -> Long.compare(a[0], b[0]));

        dist[dest] = 0;
        pq.offer(new long[]{0, dest});

        while (!pq.isEmpty()) {
            long[] curr = pq.poll();
            long d = curr[0];
            int u = (int) curr[1];

            if (d > dist[u]) continue;

            for (ArrayList<Integer> edge : adj.get(u - 1)) {
                int v = edge.get(0);
                int w = edge.get(1);

                if (dist[u] + w < dist[v]) {
                    dist[v] = dist[u] + w;
                    pq.offer(new long[]{dist[v], v});
                }
            }
        }

        ArrayList<Integer> path = new ArrayList<>();

        if (dist[src] == Long.MAX_VALUE) {
            path.add(-1);
            return path;
        }

        int u = src;
        path.add(u);

        while (u != dest) {
            int next = Integer.MAX_VALUE;

            for (ArrayList<Integer> edge : adj.get(u - 1)) {
                int v = edge.get(0);
                int w = edge.get(1);

                if (dist[v] != Long.MAX_VALUE &&
                    dist[u] == dist[v] + w) {
                    next = Math.min(next, v);
                }
            }

            u = next;
            path.add(u);
        }

        return path;
    }
}