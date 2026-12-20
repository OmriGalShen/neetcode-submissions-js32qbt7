class Solution {
    /*
    N  - s.length

    state:
    dp[i][j] = longest palindromic subsequence's length in s[i,..,j] 
    0 <= i <= j < N

    transition:
    dp[i][j] =

    if s[i] == [j]:
        2 + dp[i+1][j-1]
    else:
        max(dp[i+1][j], dp[i][j-1])

    base cases:
    dp[i][j] = 1 for every i == j

    result:
    dp[0][N-1]

    time: O(N^2)
    space: O(N^2)
    */
    public int longestPalindromeSubseq(String s) {
        int n = s.length();
        int[] prevRow = new int[n];
        int[] currRow = new int[n];

        for(int i=n-1;i>=0;i--){
            currRow[i] = 1;
            for(int j=i+1;j<n;j++){
                if(s.charAt(i) == s.charAt(j)){
                    currRow[j] = 2 + prevRow[j-1];
                } else{
                    currRow[j] = Math.max(prevRow[j], currRow[j-1]);
                }
            }
            int[] temp = prevRow;
            prevRow = currRow;
            currRow = temp; 
        }
        return prevRow[n-1];
    }
}