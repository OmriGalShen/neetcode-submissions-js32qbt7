class Solution {
    // time: O(N*M)
    // space: O(1)
    public int strStr(String haystack, String needle) {
        int n = haystack.length();
        int m = needle.length();
        for(int i=0;i<n-m+1;i++){
            int j = 0;
            while(j < m){
                if(haystack.charAt(i+j) != needle.charAt(j)){
                    break;
                }
                j++;
            }
            if(j == m){
                return i;
            }
        } 
        return -1;
    }
}