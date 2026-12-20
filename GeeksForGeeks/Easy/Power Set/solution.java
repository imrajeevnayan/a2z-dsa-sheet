
class Solution {
    public ArrayList<String> powerSet(String s) {
        ArrayList<String> ans = new ArrayList<>();
        solve(s, 0, "", ans);
        return ans;
    }

    void solve(String s, int i, String curr, ArrayList<String> ans) {
        if (i == s.length()) {
            ans.add(curr);
            return;
        }

        solve(s, i + 1, curr, ans);
        solve(s, i + 1, curr + s.charAt(i), ans);
    }
}
