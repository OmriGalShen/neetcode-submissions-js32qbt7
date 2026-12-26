class Solution {
    // N - strs.length, L - length of max word in strs
    // time: O(N*L)
    // space: O(1)
    public String longestCommonPrefix(String[] strs) {
        if (strs == null || strs.length == 0) {
            return "";
        }
        int i = 0;
        String firstWord = strs[0];
        for (; i < firstWord.length(); i++) {
            for (int j = 1; j < strs.length; j++) {
                String word = strs[j];
                if (i >= word.length() || firstWord.charAt(i) != word.charAt(i)) {
                    return firstWord.substring(0, i);
                }
            }
        }
        return firstWord;
    }
}