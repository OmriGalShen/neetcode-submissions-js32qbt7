class Solution {
    // time: O(N*log(N))
    // space: O(N)
    public int[][] merge(int[][] intervals) {
        Arrays.sort(intervals, Comparator.comparingInt(i -> i[0]));
        Deque<int[]> stack = new ArrayDeque<>();
        stack.add(intervals[0]);
        for(int i=1;i<intervals.length;i++){
            int[] interval = intervals[i];
            if(interval[0] > stack.peek()[1]){
                stack.push(interval);
            } else{
                int[] prevInterval = stack.pop();
                int newStart = prevInterval[0];
                int newEnd = Math.max(prevInterval[1], interval[1]);
                stack.push(new int[]{newStart, newEnd});
            }
        }
        int size = stack.size();
        int[][] result = new int[size][2];
        for(int i=size-1;i>=0;i--){
            result[i] = stack.pop();
        }
        return result;
    }
}
