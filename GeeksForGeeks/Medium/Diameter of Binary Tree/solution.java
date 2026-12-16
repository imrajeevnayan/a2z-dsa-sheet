class Solution {
    int maxDiameter = 0;

    public int diameter(Node root) {
        maxDiameter = 0;
        height(root);
        return maxDiameter;
    }

    int height(Node root) {
        if (root == null) return 0;
        

        int left = height(root.left);
        int right = height(root.right);

        // Update maximum diameter
        maxDiameter = Math.max(maxDiameter, left + right);

        // Return height of current node
        return 1 + Math.max(left, right);
    }
}