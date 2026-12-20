class Solution {
    /*
    def:
    N - s.length()

    state:
    dp[i] = number of ways to decode s[0,..,i-1]

    transition:
    dp[i] =
    way = 0
    if '1' <= s[i-1] <= '9':
        ways += dp[i-1]
    if i-2 >= 0 && 10 <= s[i-2, s-2] <= 26:
        ways += dp[i-2]      

    base cases:
    dp[0] = 1
    dp[1] = 1

    result:
    dp[N]

    time: O(N)
    space: O(N)
    */
    public int numDecodings(String s) {
        int n = s.length();
        int[] dp = new int[n+1];
        dp[0] = 1;
        dp[1] = (s.charAt(0) != '0')? 1 : 0;
        for(int i=2;i<=n;i++){
            int ways = 0;
            if(s.charAt(i-1) >= '1' && s.charAt(i-1) <= '9'){
                ways += dp[i-1];
            }
            if(i-2 >= 0){
                int twoDig = Integer.parseInt(s.substring(i-2,i));
                if(twoDig >= 10 && twoDig <= 26){
                    ways += dp[i-2];
                }
            }
            dp[i] = ways;
        }
        return dp[n];
    }
}
