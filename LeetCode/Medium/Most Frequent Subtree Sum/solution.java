class Solution {
    Map<Integer, Integer> map = new HashMap<>();
    int maxFreq = 0;

    public int[] findFrequentTreeSum(TreeNode root) {
        if (root == null) return new int[0];

        dfs(root);

        List<Integer> ans = new ArrayList<>();

        for (int sum : map.keySet()) {
            if (map.get(sum) == maxFreq) {
                ans.add(sum);
            }
        }

        int[] res = new int[ans.size()];

        for (int i = 0; i < ans.size(); i++) {
            res[i] = ans.get(i);
        }
        return res;
    }

    int dfs(TreeNode root) {
        if (root == null) return 0;

        int left = dfs(root.left);
        int right = dfs(root.right);

        int sum = root.val + left + right;

        map.put(sum, map.getOrDefault(sum, 0) + 1);
        maxFreq = Math.max(maxFreq, map.get(sum));

        return sum;
    }
}