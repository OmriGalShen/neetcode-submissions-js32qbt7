class Solution {
    /*
    N - days.length

    state:
    dp[i] = minimum number of dollars you need to travel in up to day i-1
    0 <= i <= 365 

    transition:
    dp[i] = 
    if i - 1 not in days:
        dp[i-1]
    else:
        min(dp[i-1]+costs[0], dp[i-7]+costs[1], dp[i-30]+costs[2])

    base cases:
    dp[0] = 0

    result:
    dp[days[days.length-1]]

    time: O(365) = O(1)
    space: O(365) = O(1)
    */
    public int mincostTickets(int[] days, int[] costs) {
        int n = days.length;
        int lastDay = days[days.length-1];
        int[] dp = new int[lastDay+1];
        Set<Integer> travelDaySet = new HashSet<>();
        for(int day:days){
            travelDaySet.add(day);
        }

        for(int day=1;day<=lastDay;day++){
            if(!travelDaySet.contains(day)){
                dp[day] = dp[day-1];
                continue;
            }
            int val = dp[day-1] + costs[0];
            val = Math.min(val, dp[Math.max(0,day-7)] + costs[1]);
            val = Math.min(val, dp[Math.max(0,day-30)] + costs[2]);
            dp[day] = val;
        }

        return dp[lastDay];
    }
}