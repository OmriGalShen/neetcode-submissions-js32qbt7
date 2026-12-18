class Solution {
    // time: O(N)
    // space: O(1)
    public int characterReplacement(String s, int k) {
        int maxLen = 0;
        int[] count = new int[26];
        int l = 0;
        for (int r = 0; r < s.length(); r++) {
            char c = s.charAt(r);
            count[c - 'A']++;
            while (l <= r && r - l + 1 - getMax(count) > k) {
                count[s.charAt(l) - 'A']--;
                l++;
            }
            maxLen = Math.max(maxLen, r - l + 1);
        }
        return maxLen;
    }

    private int getMax(int[] count) {
        int max = 0;
        for (int c : count) {
            max = Math.max(max, c);
        }
        return max;
    }
}
