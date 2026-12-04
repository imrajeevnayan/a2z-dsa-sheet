class MapSum {

    class TrieNode {
        TrieNode[] child = new TrieNode[26];
        int sum = 0;
    }

    private TrieNode root;
    private HashMap<String, Integer> map;

    public MapSum() {
        root = new TrieNode();
        map = new HashMap<>();
    }

    public void insert(String key, int val) {
        int oldVal = map.getOrDefault(key, 0);
        int delta = val - oldVal;

        map.put(key, val);

        TrieNode curr = root;
        curr.sum += delta;

        for (char ch : key.toCharArray()) {
            int idx = ch - 'a';

            if (curr.child[idx] == null) {
                curr.child[idx] = new TrieNode();
            }

            curr = curr.child[idx];
            curr.sum += delta;
        }
    }

    public int sum(String prefix) {
        TrieNode curr = root;

        for (char ch : prefix.toCharArray()) {
            int idx = ch - 'a';

            if (curr.child[idx] == null) return 0;
            curr = curr.child[idx];
        }
        return curr.sum;
    }
}