class Solution {
    public boolean isBipartite(ArrayList<ArrayList<Integer>> adj) {

        int n = adj.size();
        int[] color = new int[n];

        Arrays.fill(color, -1);

        for (int i = 0; i < n; i++) {

            if (color[i] != -1)
                continue;

            Queue<Integer> q = new LinkedList<>();
            q.offer(i);
            color[i] = 0;

            while (!q.isEmpty()) {

                int node = q.poll();

                for (int nei : adj.get(node)) {

                    if (color[nei] == -1) {
                        color[nei] = 1 - color[node];
                        q.offer(nei);
                    }
                    else if (color[nei] == color[node]) {
                        return false;
                    }
                }
            }
        }

        return true;
    }
}