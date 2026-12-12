class Solution {
    public ArrayList<Integer> minHeightRoot(ArrayList<ArrayList<Integer>> adj) {

        int n = adj.size();
        ArrayList<Integer> ans = new ArrayList<>();

        if (n == 1) {
            ans.add(0);
            return ans;
        }

        int[] degree = new int[n];
        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            degree[i] = adj.get(i).size();

            if (degree[i] == 1) {
                q.offer(i);
            }
        }

        int remainingNodes = n;

        while (remainingNodes > 2) {

            int size = q.size();
            remainingNodes -= size;

            for (int i = 0; i < size; i++) {

                int leaf = q.poll();

                for (int neighbor : adj.get(leaf)) {

                    degree[neighbor]--;

                    if (degree[neighbor] == 1) {
                        q.offer(neighbor);
                    }
                }
            }
        }

        while (!q.isEmpty()) {
            ans.add(q.poll());
        }

        return ans;
    }
}