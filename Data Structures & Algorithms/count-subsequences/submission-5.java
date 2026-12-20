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
    space: O(M)
    */
    public int numDistinct(String s, String t) {
        int n = s.length();
        int m = t.length();
        if(m > n){
            return 0; 
        }

        int[] dp = new int[m+1];
        dp[0] = 1;

        for(int i=1;i<=n;i++){
            for(int j=m;j>=1;j--){
                if(s.charAt(i-1) == t.charAt(j-1)){
                    dp[j] = dp[j] + dp[j-1];
                } else{
                    dp[j] = dp[j];
                }
            }
        }
        return dp[m];
    }
}
