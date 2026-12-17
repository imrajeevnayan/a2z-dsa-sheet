class Solution {
    public boolean findPairs(int arr[]) {
        HashMap<Integer, int[]> map = new HashMap<>();

        for (int i = 0; i < arr.length; i++) {
            for (int j = i + 1; j < arr.length; j++) {
                int sum = arr[i] + arr[j];

                if (map.containsKey(sum)) {
                    int[] pair = map.get(sum);

                    if (pair[0] != i && pair[0] != j &&  pair[1] != i && pair[1] != j)  return true;
                } 
                
                else {
                    map.put(sum, new int[]{i, j});
                }
            }
        }
        return false;
    }
}