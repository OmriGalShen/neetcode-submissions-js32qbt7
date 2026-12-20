class Solution {
    /*
    L - strs.length, M - m, N - n

    dp[i][j][k] = max subset length from strs[0,..,i-1] with at most j zeros and k ones
    0 <= i <= L
    0 <= j <= M
    0 <= k <= N

    recursive:
    dp[i][j][k] = 
    skip - dp[i-1][j][k]
    take - 1 + dp[i-1][j-zero_count(strs[i-1])][j-one_count(strs[i-1])] if valid range else 0
    max(skip, take)

    retsult:
    dp[L][M][N]

    time: O(L*M*N)
    space: O(L*M*N)
    */
    public int findMaxForm(String[] strs, int m, int n) {
        if(strs == null || strs.length == 0){
            return 0;
        }
        int l = strs.length;
        int[][][] dp = new int[l+1][m+1][n+1];

        for(int i=1;i<=l;i++){
            int oneCount = 0;
            int zeroCount = 0;
            for(char c:strs[i-1].toCharArray()){
                if(c == '1'){
                    oneCount++;
                } else{
                    zeroCount++;
                }
            }
            for(int j=0;j<=m;j++){
                for(int k=0;k<=n;k++){
                    int skip = dp[i-1][j][k];
                    int take = 0;
                    if(j-zeroCount >= 0 && k-oneCount >= 0){
                        take = 1 + dp[i-1][j-zeroCount][k-oneCount];
                    }
                    dp[i][j][k] = Math.max(skip, take);
                }
            }
        }
        return dp[l][m][n];
    }
}