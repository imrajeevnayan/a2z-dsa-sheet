class Solution {
    public boolean catHat(String s) {
        int catCount = 0;
        int hatCount = 0;

        for (int i = 0; i <= s.length() - 3; i++) {
            String sub = s.substring(i, i + 3);

            if (sub.equals("cat")) catCount++;
            else if (sub.equals("hat"))  hatCount++;
            
        }
        return catCount == hatCount;
    }
}