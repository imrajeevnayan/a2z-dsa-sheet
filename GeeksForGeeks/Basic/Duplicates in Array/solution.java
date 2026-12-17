class Solution {
    public List<Integer> findDuplicates(int[] arr) {
        List<Integer> ans = new ArrayList<>();
        HashMap<Integer, Integer> map = new HashMap<>();

        // Step 1: Count frequency
        for (int num : arr) map.put(num, map.getOrDefault(num, 0) + 1);
        

        // Step 2: Find duplicates in original order
        for (int num : arr) {
            if (map.get(num) > 1) {
                ans.add(num);
                map.put(num, 0);
            }
        }

        // Step 3: If no duplicates
        if (ans.isEmpty()) ans.add(-1);
        
        return ans;
    }
}