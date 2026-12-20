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
        int[][] dp = new int[n][n];
        for(int i =0;i<n;i++){
            dp[i][i] = 1;
        }
        for(int i=n-1;i>=0;i--){
            for(int j=i+1;j<n;j++){
                if(s.charAt(i) == s.charAt(j)){
                    dp[i][j] = 2 + dp[i+1][j-1];
                } else{
                    dp[i][j] = Math.max(dp[i+1][j], dp[i][j-1]);
                }
            }
        }
        return dp[0][n-1];
    }
}