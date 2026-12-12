class Solution {
    // N - haystack.length(), M - needle.length()
    // time: O(N+M)
    // space: O(M)
    public int strStr(String haystack, String needle) {
        int n = haystack.length();
        int m = needle.length();
        if (n < m) {
            return -1;
        }
        if (m == 0) {
            return 0;
        }
        int[] lps = new int[m];
        int i = 1, len = 0;
        while (i < m) {
            if (haystack.charAt(i) == needle.charAt(len)) {
                len++;
                lps[i] = len;
                i++;
            } else if (len == 0) {
                i++;
            } else {
                len = lps[len - 1];
            }
        }
        i = 0;
        int j = 0;
        while (i < n) {
            if (haystack.charAt(i) == needle.charAt(j)) {
                i++;
                j++;
                if (j == m) {
                    return i - j;
                }
            } else if (j == 0) {
                i++;
            } else {
                j = lps[j - 1];
            }
        }
        return -1;
    }
}