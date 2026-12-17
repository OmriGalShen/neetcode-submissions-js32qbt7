
/*
N - n

dp[i] = number of distinct ways to climb to level i

dp[i] = dp[i-1] + dp[i-2]

base cases:
dp[0] = 0
dp[1] = 1
dp[2] = 2

result:
dp[n]

time: O(N)
space: O(1)
*/
class Solution {
    public int climbStairs(int n) {
        if(n <= 2){
            return n;
        }
        int prev2 = 1;
        int prev1 = 2;
        for(int i=3;i<=n;i++){
            int curr = prev1 + prev2;
            prev2 = prev1;
            prev1 = curr;
        }
        return prev1;
    }
}
