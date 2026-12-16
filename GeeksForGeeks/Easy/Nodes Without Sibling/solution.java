import java.util.*;

class Solution {
    public List<Integer> noSibling(Node root) {
        List<Integer> ans = new ArrayList<>();

        dfs(root, ans);

        if (ans.isEmpty()) {
            ans.add(-1);
        }

        Collections.sort(ans);
        return ans;
    }

    void dfs(Node root, List<Integer> ans) {
        if (root == null) {
            return;
        }

        // Only left child exists
        if (root.left != null && root.right == null) {
            ans.add(root.left.data);
        }

        // Only right child exists
        if (root.right != null && root.left == null) {
            ans.add(root.right.data);
        }

        dfs(root.left, ans);
        dfs(root.right, ans);
    }
}