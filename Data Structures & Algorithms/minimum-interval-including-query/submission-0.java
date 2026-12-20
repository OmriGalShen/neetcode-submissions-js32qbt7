class Solution {
    // time: O(N*log(N) + Q*log(Q))
    // space: O(N+Q)
    public int[] minInterval(int[][] intervals, int[] queries) {
        int n = intervals.length;
        int m = queries.length;
        int[] output = new int[m];
        Arrays.fill(output, -1);

        Arrays.sort(intervals, Comparator.comparingInt(i -> i[0]));

        int[][] sortedQuries = new int[m][2];
        for(int j=0;j<m;j++){
            sortedQuries[j] = new int[]{queries[j], j};
        }
        Arrays.sort(sortedQuries, Comparator.comparingInt(q -> q[0]));

        Queue<int[]> minHeap = new PriorityQueue<>(Comparator.comparingInt(a -> a[0]));
        int i = 0;
        for(int[] query:sortedQuries){
            int q = query[0];
            int j = query[1];

            while(i < n && intervals[i][0] <= q){
                int len = intervals[i][1] - intervals[i][0] + 1;
                minHeap.offer(new int[]{len, intervals[i][1]});
                i++;
            }

            while(!minHeap.isEmpty() && minHeap.peek()[1] < q){
                minHeap.poll();
            }

            if(!minHeap.isEmpty()){
                output[j] = minHeap.peek()[0];
            }
        }
        return output;
    }
}
