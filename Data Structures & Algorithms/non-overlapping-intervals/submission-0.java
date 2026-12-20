class Solution {
    // time: O(N*log(N))
    // space: O(1)
    public int eraseOverlapIntervals(int[][] intervals) {
        int result = 0;
        Arrays.sort(intervals, Comparator.comparingInt(i -> i[0]));
        int lastEnd = intervals[0][1];
        for(int i=1;i<intervals.length;i++){
            int[] interval = intervals[i];
            if(interval[0] >= lastEnd){
                lastEnd = interval[1];
            } else{
                result++;
                lastEnd = Math.min(lastEnd, interval[1]);
            }
        }

        return result;
    }
}
