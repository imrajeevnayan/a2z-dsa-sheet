class Solution {
    public String removeChars(String s1, String s2) {
        HashSet<Character> set = new HashSet<>();

        for (char ch : s2.toCharArray())  set.add(ch);
        

        StringBuilder sb = new StringBuilder();

        for (char ch : s1.toCharArray()) {
            if (!set.contains(ch)) {
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}