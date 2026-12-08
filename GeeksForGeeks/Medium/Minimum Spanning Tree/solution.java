class Solution {
    public int primMST(ArrayList<ArrayList<ArrayList<Integer>>> adj) {

        int V = adj.size();
        PriorityQueue<int[]> pq = new PriorityQueue<>((a, b) -> a[1] - b[1]);

        boolean[] vis = new boolean[V];

        pq.offer(new int[]{0, 0}); // {node, weight}
        int mstWeight = 0;

        while (!pq.isEmpty()) {
            int[] curr = pq.poll();

            int node = curr[0];
            int wt = curr[1];

            if (vis[node]) continue;
            

            vis[node] = true;
            mstWeight += wt;

            for (ArrayList<Integer> edge : adj.get(node)) {
                int nextNode = edge.get(0);
                int nextWt = edge.get(1);

                if (!vis[nextNode]) {
                    pq.offer(new int[]{nextNode, nextWt});
                }
            }
        }

        return mstWeight;
    }
}