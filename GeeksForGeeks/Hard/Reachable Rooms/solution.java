class Solution {

    void dfs1(int u, ArrayList<ArrayList<Integer>> adj,
              boolean[] vis, Stack<Integer> st) {

        vis[u] = true;

        for (int v : adj.get(u)) {
            if (!vis[v]) dfs1(v, adj, vis, st);
        }

        st.push(u);
    }

    void dfs2(int u, ArrayList<ArrayList<Integer>> rev,
              boolean[] vis, int[] comp, int id) {

        vis[u] = true;
        comp[u] = id;

        for (int v : rev.get(u)) {
            if (!vis[v]) dfs2(v, rev, vis, comp, id);
        }
    }

    int reachableRooms(int n, int gates[][]) {

        ArrayList<ArrayList<Integer>> adj = new ArrayList<>();
        ArrayList<ArrayList<Integer>> rev = new ArrayList<>();

        for (int i = 0; i <= n; i++) {
            adj.add(new ArrayList<>());
            rev.add(new ArrayList<>());
        }

        for (int[] e : gates) {
            int u = e[0];
            int v = e[1];

            adj.get(u).add(v);
            rev.get(v).add(u);
        }

        Stack<Integer> st = new Stack<>();
        boolean[] vis = new boolean[n + 1];

        for (int i = 1; i <= n; i++) {
            if (!vis[i]) {
                dfs1(i, adj, vis, st);
            }
        }

        Arrays.fill(vis, false);

        int[] comp = new int[n + 1];
        int sccCount = 0;

        while (!st.isEmpty()) {
            int node = st.pop();

            if (!vis[node]) {
                dfs2(node, rev, vis, comp, sccCount++);
            }
        }

        int[] size = new int[sccCount];
        int[] outDeg = new int[sccCount];

        for (int i = 1; i <= n; i++) {
            size[comp[i]]++;
        }

        for (int[] e : gates) {
            int u = e[0];
            int v = e[1];

            if (comp[u] != comp[v]) {
                outDeg[comp[u]]++;
            }
        }

        int sink = -1;

        for (int i = 0; i < sccCount; i++) {
            if (outDeg[i] == 0) {

                if (sink != -1) {
                    return 0; // multiple sink SCCs
                }

                sink = i;
            }
        }

        return size[sink];
    }
}