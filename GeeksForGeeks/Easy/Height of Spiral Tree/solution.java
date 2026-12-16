class Solution {
    public int findTreeHeight(Node root) {
        if (root == null) {
            return -1;
        }

        // Check if current node is a leaf
        if (root.left != null && root.right != null &&
            root.left.right == root &&
            root.right.left == root) {
            return 0;
        }

        int left = findTreeHeight(root.left);
        int right = findTreeHeight(root.right);

        return 1 + Math.max(left, right);
    }
}