class Solution {
    /*
    N - word1.length, M = word2.length

    state:
    dp[i][j] = minimum number of operations to make word1[0,..,i-1] equal word2[0,..,j-1]
    0 <= i <= N
    0 <= j <= M

    transition:
    dp[i][j]:
        if word1[i-1] == word2[j-1]:
            dp[i-1][j-1]
        else:
            1 + min(dp[i-1][j-1], dp[i-1][j], dp[i][j-1])

    base cases:
    dp[0][0 <= j <= M] = j
    dp[0 <= i <= N][0] = i

    result:
    dp[N][M]

    time: O(N*M)
    space: O(min(N,M))
    */
    public int minDistance(String word1, String word2) {
        int n = word1.length();
        int m = word2.length();
        if (m > n) {
            return minDistance(word2, word1);
        }
        int[] prevRow = new int[m + 1];
        int[] currRow = new int[m + 1];

        for (int j = 0; j <= m; j++) {
            prevRow[j] = j;
            currRow[j] = j;
        }

        for (int i = 1; i <= n; i++) {
            currRow[0] = i; 
            for (int j = 1; j <= m; j++) {
                if (word1.charAt(i - 1) == word2.charAt(j - 1)) {
                    currRow[j] = prevRow[j - 1];
                } else {
                    currRow[j] = 1 + Math.min(prevRow[j - 1], Math.min(currRow[j - 1], prevRow[j]));
                }
            }
            int[] temp = prevRow;
            prevRow = currRow;
            currRow = temp;
        }

        return prevRow[m];
    }
}
