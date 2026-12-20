class Solution {
    // time: O(N^2)
    // space: O(N)
    public String longestPalindrome(String s) {
        int maxLen = 0;
        int bestL = -1;
        int n = s.length();
        for (int i = 0; i < n; i++) {
            // odd
            int l = i, r = i;
            while (l >= 0 && r < n && s.charAt(l) == s.charAt(r)) {
                if (r - l + 1 > maxLen) {
                    maxLen = r - l + 1;
                    bestL = l;
                }
                l--;
                r++;
            }
            // even
            l = i;
            r = i + 1;
            while (l >= 0 && r < n && s.charAt(l) == s.charAt(r)) {
                if (r - l + 1 > maxLen) {
                    maxLen = r - l + 1;
                    bestL = l;
                }
                l--;
                r++;
            }
        }
        return (bestL == -1)? "" : s.substring(bestL, bestL + maxLen);
    }
}
