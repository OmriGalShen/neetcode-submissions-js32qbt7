class Solution {
    /*
    N - s1.length, M - s2.length, L - s3.length

    state:
    dp[i][j] = can s3[0,..,i+j-1] be formed from s1[0,..,i-1] and s2[0,..,j-1]
    0 <= i <= N
    0 <= j <= M

    transition:
    dp[i][j] =
    op1 - s1[i-1] == s3[i+j-1] - dp[i-1][j] else false
    op2 - s2[j-1] == s3[i+j-1] - dp[i][j-1] else false
    = op1 || op2

    base cases:
    dp[0][0] = true
    dp[1 <= i <= N][0] = s1[i-1] == s3[i-1] && dp[i-1][0]
    dp[0][1 <= j <= M] = s2[j-1] == s3[j-1] && dp[0][j-1]

    result:
    dp[N][M]

    time: O(N*M)
    space: O(min(N,M))
    */
    public boolean isInterleave(String s1, String s2, String s3) {
        int n = s1.length();
        int m = s2.length();
        int l = s3.length();
        if (n + m != l) {
            return false;
        }
        if (m > n) {
            return isInterleave(s2, s1, s3);
        }
        boolean[] dp = new boolean[m + 1];
        dp[0] = true;
        for (int j = 1; j <= m; j++) {
            if (s2.charAt(j - 1) != s3.charAt(j - 1)) {
                break;
            }
            dp[j] = true;
        }

        for (int i = 1; i <= n; i++) {
            dp[0] = dp[0] && (s1.charAt(i - 1) == s3.charAt(i - 1));
            for (int j = 1; j <= m; j++) {
                boolean op1 = dp[j] && (s1.charAt(i - 1) == s3.charAt(i + j - 1));
                boolean op2 = dp[j - 1] && (s2.charAt(j - 1) == s3.charAt(i + j - 1));
                dp[j] = op1 || op2;
            }
        }

        return dp[m];
    }
}
