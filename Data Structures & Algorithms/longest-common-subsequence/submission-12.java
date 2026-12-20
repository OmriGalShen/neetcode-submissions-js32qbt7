class Solution {
    /*
    N - text1.length, M - text2.length

    state:
    dp[i][j] - longest common subsequence between text1[0,..i-1] and text2[0,..,j-1]
    0 <= i <= N
    0 <= j <= M

    transition:
    dp[i][j]:
    if text1[i-1] == text2[j-1]:
        1 + dp[i-1][j-1]
    else:
        max(dp[i-1][j], dp[i][j-1])

    base cases:
    dp[0][0 <= j <= M] = 0
    dp[0 <= i <=N][0] = 0

    result:
    dp[N][M]

    time: O(N*M)
    space: O(N*M)
    */
    public int longestCommonSubsequence(String text1, String text2) {
        int n = text1.length();
        int m = text2.length();
        int[][] dp = new int[n+1][m+1];

        for(int i=1;i<=n;i++){
            for(int j=1;j<=m;j++){
                if(text1.charAt(i-1) == text2.charAt(j-1)){
                    dp[i][j] = 1 + dp[i-1][j-1];
                } else{
                    dp[i][j] = Math.max(dp[i-1][j], dp[i][j-1]);
                }
            }
        }
        return dp[n][m];
    }
}
