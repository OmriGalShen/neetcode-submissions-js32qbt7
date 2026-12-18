class Solution {
    // time: O(N)
    // space: O(1)
    public int characterReplacement(String s, int k) {
        int maxLen = 0;
        int[] count = new int[26];
        int l = 0;
        int maxFreq = 0;
        for (int r = 0; r < s.length(); r++) {
            char c = s.charAt(r);
            count[c - 'A']++;
            maxFreq = Math.max(maxFreq, count[c - 'A']);
            while (l <= r && r - l + 1 - maxFreq > k) {
                count[s.charAt(l) - 'A']--;
                l++;
            }
            maxLen = Math.max(maxLen, r - l + 1);
        }
        return maxLen;
    }
}
