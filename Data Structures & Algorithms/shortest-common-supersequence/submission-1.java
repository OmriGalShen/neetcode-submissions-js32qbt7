class Solution {
    /*
    N - str1.length
    M - str2.length

    state:
    dp[i][j] = max length LCS of str1[0,..,i-1] and str2[0,..,j-1]
    0 <= i <= N
    0 <= j <= M

    transition:
    dp[i][j]
    if strs1[i-1] == strs2[j-1]:
        1 + dp[i-1][j-1]
    else:
        max(dp[i-1][j], dp[i][j-1])

    base cases:
    dp[0 <= i <= N][0] = i
    dp[0][0 <= j <= M] = j

    result:
    iterate backwards from dp[N][M]
    and rebuild the chacaters backward which were found optimal

    time: O(N*M)
    space: O(N*M)
    */
    public String shortestCommonSupersequence(String str1, String str2) {
        int n = str1.length();
        int m = str2.length();
        int[][] dp = new int[n + 1][m + 1];
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (str1.charAt(i - 1) == str2.charAt(j - 1)) {
                    dp[i][j] = 1 + dp[i - 1][j - 1];
                } else {
                    dp[i][j] = Math.max(dp[i - 1][j], dp[i][j - 1]);
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        int i = n, j = m;
        while (i > 0 && j > 0) {
            if(str1.charAt(i - 1) == str2.charAt(j - 1)){
                sb.append(str1.charAt(i-1));
                i--;
                j--;
            }
            else if (dp[i - 1][j] > dp[i][j - 1]) {
                sb.append(str1.charAt(i-1));
                i--;
            } else {
                sb.append(str2.charAt(j-1));
                j--;
            }
        }
        while (i > 0) {
            sb.append(str1.charAt(i-1));
            i--;
        }
        while (j > 0) {
            sb.append(str2.charAt(j-1));
            j--;
        }

        return sb.reverse().toString();
    }
}