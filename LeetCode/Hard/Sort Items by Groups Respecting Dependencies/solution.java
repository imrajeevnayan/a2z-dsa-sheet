class Solution {
    public int[] sortItems(int n, int m, int[] group, List<List<Integer>> beforeItems) {
        // Assign unique groups to ungrouped items
        for (int i = 0; i < n; i++) {
            if (group[i] == -1) {
                group[i] = m++;
            }
        }
        // Item graph
        List<Integer>[] itemGraph = new ArrayList[n];
        int[] itemIndegree = new int[n];

        for (int i = 0; i < n; i++) {
            itemGraph[i] = new ArrayList<>();
        }
        // Group graph
        List<Integer>[] groupGraph = new ArrayList[m];
        int[] groupIndegree = new int[m];

        for (int i = 0; i < m; i++) {
            groupGraph[i] = new ArrayList<>();
        }

        // Build graphs
        for (int curr = 0; curr < n; curr++) {

            for (int prev : beforeItems.get(curr)) {

                // Item dependency
                itemGraph[prev].add(curr);
                itemIndegree[curr]++;

                // Group dependency
                if (group[prev] != group[curr]) {
                    groupGraph[group[prev]].add(group[curr]);
                    groupIndegree[group[curr]]++;
                }
            }
        }

        List<Integer> itemOrder = topoSort(itemGraph, itemIndegree, n);
        if (itemOrder.size() != n) {
            return new int[0];
        }

        List<Integer> groupOrder = topoSort(groupGraph, groupIndegree, m);
        if (groupOrder.size() != m) {
            return new int[0];
        }

        // Group items according to item topological order
        Map<Integer, List<Integer>> groupToItems = new HashMap<>();

        for (int item : itemOrder) {
            groupToItems
                    .computeIfAbsent(group[item], k -> new ArrayList<>())
                    .add(item);
        }

        List<Integer> result = new ArrayList<>();

        for (int grp : groupOrder) {
            result.addAll(
                    groupToItems.getOrDefault(grp, new ArrayList<>())
            );
        }

        int[] ans = new int[n];

        for (int i = 0; i < n; i++) {
            ans[i] = result.get(i);
        }

        return ans;
    }

    private List<Integer> topoSort(List<Integer>[] graph,
                                   int[] indegree,
                                   int size) {

        Queue<Integer> q = new LinkedList<>();

        for (int i = 0; i < size; i++) {
            if (indegree[i] == 0) {
                q.offer(i);
            }
        }

        List<Integer> order = new ArrayList<>();

        while (!q.isEmpty()) {

            int node = q.poll();
            order.add(node);

            for (int next : graph[node]) {
                if (--indegree[next] == 0) {
                    q.offer(next);
                }
            }
        }

        return order;
    }
}