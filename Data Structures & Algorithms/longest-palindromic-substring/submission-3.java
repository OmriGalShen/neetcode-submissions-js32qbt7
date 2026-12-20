class Solution {
    // time: O(N^2)
    // space: O(1)
    public String longestPalindrome(String s) {
        int n = s.length();
        int maxLen = 0;
        int bestL = -1;
        for (int i = 0; i < n; i++) {
            // even
            int l = i, r = i + 1;
            while (l >= 0 && r < n && s.charAt(l) == s.charAt(r)) {
                if (r - l + 1 > maxLen) {
                    maxLen = r - l + 1;
                    bestL = l;
                }
                l--;
                r++;
            }
            // odd
            l = i;
            r = i;
            while (l >= 0 && r < n && s.charAt(l) == s.charAt(r)) {
                if (r - l + 1 > maxLen) {
                    maxLen = r - l + 1;
                    bestL = l;
                }
                l--;
                r++;
            }
        }
        return (bestL == -1) ? "" : s.substring(bestL, bestL + maxLen);
    }
}
