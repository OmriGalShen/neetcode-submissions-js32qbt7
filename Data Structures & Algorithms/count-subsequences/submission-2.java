class Solution {
    /*

    N - s.length, M - t.length

    state:
    dp[i][j] = number of distinct subsequences of s[0,..,i-1] which are equal to t[0,..,j-1]
    0 <= i <= N
    0 <= j <= M

    transition:
    dp[i][j] = 
    if s[i-1] == t[i-1]:
        dp[i-1][j] + dp[i-1][j-1]
    else:
        dp[i-1][j]

    base cases:
    dp[0][0 <= j <= M] = 0 
    dp[0 <= i <= N][0] = 1 

    result:
    dp[N][M]

    time: O(N*M)
    space: O(N*M)
    */
    public int numDistinct(String s, String t) {
        int n = s.length();
        int m = t.length();
        int[][] dp = new int[n+1][m+1];

        for(int i=0;i<=n;i++){
            dp[i][0] = 1;
        }
        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                if(s.charAt(i-1) == t.charAt(j-1)){
                    dp[i][j] = dp[i-1][j] + dp[i-1][j-1];
                } else{
                    dp[i][j] = dp[i-1][j];
                }
            }
        }
        return dp[n][m];
    }
}
