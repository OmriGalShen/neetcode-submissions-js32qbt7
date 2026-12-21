class Solution {
    /*
    def:
    N - s.length(), M wordDict.size() 

    state:
    dp[i] = s[0,,..,i-1] can be segmented 

    transition:
    dp[i] = true if exist s[j-1,..,i-1] which is a word and dp[i-word.length-1] is true 

    result:
    dp[N-1]

    time: O(N^2)
    space: O(N)
    */
    public boolean wordBreak(String s, List<String> wordDict) {
        int n = s.length();
        Set<String> set = new HashSet<>();
        for(String word:wordDict){
            set.add(word);
        }
        boolean[] dp = new boolean[n+1];
        dp[0] = true;

        for(int i=1;i<=n;i++){
            for(int j=i;j>=1;j--){
                String word = s.substring(j-1, i);
                if(!set.contains(word) || i-word.length() < 0){
                    continue;
                }
                if(dp[i-word.length()]){
                    dp[i] = true;
                    break;
                }
            }
        }

        return dp[n];
    }
}
