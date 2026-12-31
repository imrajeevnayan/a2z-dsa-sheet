class Solution {
    public boolean validateBinaryTreeNodes(int n, int[] leftChild, int[] rightChild) {
        int[] indegree = new int[n];

        for (int i = 0; i < n; i++) {
            if (leftChild[i] != -1) {
                if (++indegree[leftChild[i]] > 1) return false;
            }

            if (rightChild[i] != -1) {
                if (++indegree[rightChild[i]] > 1) return false;
            }
        }

        int root = -1;

        for (int i = 0; i < n; i++) {
            if (indegree[i] == 0) {
                if (root != -1) return false;
                root = i;
            }
        }

        if (root == -1) return false;

        Queue<Integer> q = new LinkedList<>();
        boolean[] visited = new boolean[n];

        q.offer(root);
        visited[root] = true;
        int count = 0;

        while (!q.isEmpty()) {
            int node = q.poll();
            count++;

            int left = leftChild[node];
            int right = rightChild[node];

            if (left != -1) {
                if (visited[left]) return false;
                visited[left] = true;
                q.offer(left);
            }

            if (right != -1) {
                if (visited[right]) return false;
                visited[right] = true;
                q.offer(right);
            }
        }
        return count == n;
    }
}