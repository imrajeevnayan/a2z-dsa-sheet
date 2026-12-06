class Solution {
    public ArrayList<Integer> changeBits(int n) {

        ArrayList<Integer> ans = new ArrayList<>();

        if (n == 0) {
            ans.add(1);
            ans.add(1);
            return ans;
        }

        int diff = 0;
        int pos = 0;
        int temp = n;

        while (temp > 0) {

            if ((temp & 1) == 0) {
                diff += (1 << pos);
            }

            pos++;
            temp >>= 1;
        }

        ans.add(diff);
        ans.add(n + diff);

        return ans;
    }
}