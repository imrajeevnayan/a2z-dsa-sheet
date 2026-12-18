
class Solution {
    static ArrayList<Integer> search(String pat, String txt) {
        ArrayList<Integer> ans = new ArrayList<>();

        pat = pat.toLowerCase();
        txt = txt.toLowerCase();

        int index = txt.indexOf(pat);

        while (index != -1) {
            ans.add(index);
            index = txt.indexOf(pat, index + 1);
        }

        return ans;
    }
}