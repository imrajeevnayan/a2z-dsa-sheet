class Solution {
    public String[] spellchecker(String[] wordlist, String[] queries) {
        Set<String> exact = new HashSet<>();

        Map<String, String> caseMap = new HashMap<>();
        Map<String, String> vowelMap = new HashMap<>();

        for (String word : wordlist) {
            exact.add(word);
            String lower = word.toLowerCase();

            caseMap.putIfAbsent(lower, word);

            vowelMap.putIfAbsent(normalize(lower), word);
        }
        String[] ans = new String[queries.length];

        for (int i = 0; i < queries.length; i++) {

            String query = queries[i];

            // Rule 1: Exact Match
            if (exact.contains(query)) {
                ans[i] = query;
                continue;
            }
            String lower = query.toLowerCase();

            // Rule 2: Capitalization Match
            if (caseMap.containsKey(lower)) {
                ans[i] = caseMap.get(lower);
                continue;
            }
            // Rule 3: Vowel Error Match
            String normalized = normalize(lower);

            if (vowelMap.containsKey(normalized)) {
                ans[i] = vowelMap.get(normalized);
            } else {
                ans[i] = "";
            }
        }

        return ans;
    }

    private String normalize(String word) {
        StringBuilder sb = new StringBuilder();
        for (char ch : word.toCharArray()) {
            if (isVowel(ch))  sb.append('*');
            else sb.append(ch);    
        }
        return sb.toString();
    }
    private boolean isVowel(char ch) {
        return ch == 'a' ||  ch == 'e' || ch == 'i' ||  ch == 'o' ||  ch == 'u';
    }
}