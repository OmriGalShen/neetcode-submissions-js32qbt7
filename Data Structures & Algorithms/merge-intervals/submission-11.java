class Solution {
    // time: O(N*log(N))
    // space: O(N)
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, Comparator.comparingInt(i -> i[0]));
        List<int[]> result = new ArrayList<>();
        result.add(intervals[0]);
        for(int i=1;i<intervals.length;i++){
            int[] interval = intervals[i];
            if(interval[0] > result.get(result.size()-1)[1]){
                result.add(interval);
            } else{
                int[] prevInterval = result.get(result.size()-1);
                prevInterval[1] = Math.max(prevInterval[1], interval[1]);
            }
        }
        return result.toArray(new int[result.size()][2]);
    }
}
