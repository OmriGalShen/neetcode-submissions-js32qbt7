class Solution {
    // time: O(N*log(N))
    // space: O(N)
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, Comparator.comparingInt(i -> i[0]));
        List<int[]> list = new ArrayList<>();
        list.add(intervals[0]);
        for(int i=1;i<intervals.length;i++){
            int[] interval = intervals[i];
            if(interval[0] > list.get(list.size()-1)[1]){
                list.add(interval);
            } else{
                int[] prevInterval = list.get(list.size()-1);
                int newStart = prevInterval[0];
                prevInterval[1] = Math.max(prevInterval[1], interval[1]);
            }
        }

        int[][] result = new int[list.size()][2];
        for(int i=0;i<list.size();i++){
            result[i] = list.get(i);
        }
        return result;
    }
}
