class Solution {
    private static class TrieNode {
        TrieNode[] children = new TrieNode[26];
        boolean isWord = false;
    }

    /*
    N - s.length

    dp[i] =  minimum number of extra characters left over if you break up s[0,..,i-1] optimally

    dp[i] =

    base cases

    result
    dp[N]

    time:
    space:
    */
    public int minExtraChar(String s, String[] dictionary) {
        int n = s.length();
        TrieNode root = new TrieNode();
        for (String word : dictionary) {
            TrieNode curr = root;
            for (char c : word.toCharArray()) {
                if (curr.children[c - 'a'] == null) {
                    curr.children[c - 'a'] = new TrieNode();
                }
                curr = curr.children[c - 'a'];
            }
            curr.isWord = true;
        }
        int[] dp = new int[n + 1];

        for (int i = n - 1; i >= 0; i--) {
            dp[i] = 1 + dp[i + 1];
            TrieNode curr = root;
            for (int j = i; j < n; j++) {
                if (curr.children[s.charAt(j) - 'a'] == null) {
                    break;
                }
                curr = curr.children[s.charAt(j) - 'a'];
                if (curr.isWord) {
                    dp[i] = Math.min(dp[i], dp[j + 1]);
                }
            }
        }
        return dp[0];
    }
}