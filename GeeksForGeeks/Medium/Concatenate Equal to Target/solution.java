class Solution {
    public int countPairs(String[] arr, String target) {
        HashMap<String, Integer> map = new HashMap<>();

        for (String s : arr) map.put(s, map.getOrDefault(s, 0) + 1);
        

        int count = 0;

        for (String s : arr) {
            if (target.startsWith(s)) {
                String remaining = target.substring(s.length());

                count += map.getOrDefault(remaining, 0);

                if (s.equals(remaining)) count--;
                
            }
        }

        return count;
    }
}