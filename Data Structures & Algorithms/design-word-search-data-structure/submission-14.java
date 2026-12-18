class WordDictionary {
    private final TrieNode head = new TrieNode();

    private static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isWord;
    }

    public void addWord(String word) {
        TrieNode curr = head;
        for (char c : word.toCharArray()) {
            if (curr.children[c - 'a'] == null) {
                curr.children[c - 'a'] = new TrieNode();
            }
            curr = curr.children[c - 'a'];
        }
        curr.isWord = true;
    }

    public boolean search(String word) {
        return search(word, 0, head);
    }

    private boolean search(String word, int i, TrieNode node) {
        if (node == null) {
            return false;
        }
        if (i == word.length()) {
            return node.isWord;
        }
        char c = word.charAt(i);
        if (c == '.') {
            for (TrieNode child : node.children) {
                if (search(word, i + 1, child)) {
                    return true;
                }
            }
            return false;
        } else if (node.children[c-'a'] != null) {
            return search(word, i + 1, node.children[c-'a']);
        } else {
            return false;
        }
    }
}
