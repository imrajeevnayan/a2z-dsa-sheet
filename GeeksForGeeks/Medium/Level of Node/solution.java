class Solution {
    public int nodeLevel(ArrayList<ArrayList<Integer>> adj, int x) {

        int n = adj.size();

        boolean[] vis = new boolean[n];
        Queue<Integer> q = new LinkedList<>();

        q.offer(0);
        vis[0] = true;

        int level = 0;

        while (!q.isEmpty()) {

            int size = q.size();

            for (int i = 0; i < size; i++) {

                int node = q.poll();

                if (node == x) {
                    return level;
                }

                for (int nei : adj.get(node)) {
                    if (!vis[nei]) {
                        vis[nei] = true;
                        q.offer(nei);
                    }
                }
            }

            level++;
        }

        return -1;
    }
}