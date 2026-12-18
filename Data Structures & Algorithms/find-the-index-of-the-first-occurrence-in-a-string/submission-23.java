class Solution {
    // time: O(N+M)
    // space: O(M)
    public int strStr(String haystack, String needle) {
        int n = haystack.length();
        int m = needle.length();

        int[] lps = new int[m];
        int i=1, len = 0;
        while(i < m){
            if(needle.charAt(i) == needle.charAt(len)){
                len++;
                lps[i] = len;
                i++;
            } else if(len == 0){
                lps[i] = 0;
                i++;
            } else{
                len = lps[len-1];
            }
        } 
        i = 0;
        int j = 0;
        while(i < n){
            if(haystack.charAt(i) == needle.charAt(j)){
                i++;
                j++;
                if(j == m){
                    return i-j;
                }
            } else if(j == 0){
                i++;
            } else{
                j = lps[j-1];
            }
        }
        return -1;
    }
}