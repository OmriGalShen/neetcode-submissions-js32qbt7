class Solution {
    /*
    L - strs.length, M - m, N - n

    dp[i][j][k] = largest subset of strs[0,..,i-1] such that there are at most j 0's and k 1's in
    the subset. 0 <= i <= L 0 <= j <= m 0 <= k <= n

    dp[i][j][k] =
    skip
    take 1 + dp[i-1][j - count_zero(strs[i-1])][k - count_one(strs[i-1])]
    if j - count_zero(strs[i-1]) >= 0 && k - count_one(strs[i-1])
    Math.max(skip, take)

    base cases
    dp[0][0][0] = 1

    result
    dp[l][m][n]
    */
    public int findMaxForm(String[] strs, int m, int n) {
        int l = strs.length;
        int[][] counts = new int[l][2];
        for (int i = 0; i < l; i++) {
            int countOne = 0;
            int countZero = 0;
            for (char c : strs[i].toCharArray()) {
                if (c == '1') {
                    countOne++;
                } else {
                    countZero++;
                }
            }
            counts[i] = new int[] {countZero, countOne};
        }
        int[][] prevRow = new int[m+1][n+1];
        int[][] currRow = new int[m+1][n+1];

        for (int i = 1; i <= l; i++) {
            for (int j = 0; j <= m; j++) {
                for (int k = 0; k <= n; k++) {
                    int val = prevRow[j][k];
                    if (j - counts[i - 1][0] >= 0 && k - counts[i - 1][1] >= 0) {
                        val = Math.max(
                            val, 1 + prevRow[j - counts[i - 1][0]][k - counts[i - 1][1]]
                            );
                    }
                    currRow[j][k] = val;
                }
            }
            int[][] temp = prevRow;
            prevRow = currRow;
            currRow = temp;
        }
        return prevRow[m][n];
    }
}