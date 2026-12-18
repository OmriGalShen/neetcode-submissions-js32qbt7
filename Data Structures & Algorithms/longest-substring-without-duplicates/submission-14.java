class Solution {
    // time: O(N)
    // space: O(N)
    public int lengthOfLongestSubstring(String s) {
        Map<Character, Integer> charToInd = new HashMap<>();
        int l = 0;
        int maxLen = 0;
        for (int r = 0; r < s.length(); r++) {
            char c = s.charAt(r);
            if (charToInd.containsKey(c)) {
                l = Math.max(l, charToInd.get(c)+1);
            }
            charToInd.put(c, r);
            maxLen = Math.max(maxLen, r - l + 1);
        }
        return maxLen;
    }
}
