class Solution {
    // time: O(K*log(N))
    // space: O(N)
    public int findMaximizedCapital(int k, int w, int[] profits, int[] capital) {
        Queue<int[]> minHeap = new PriorityQueue<>(Comparator.comparingInt(a -> a[1]));
        for(int i = 0;i<profits.length;i++){
            minHeap.offer(new int[]{profits[i], capital[i]});
        }
        Queue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        int projectTaken = 0;
        while(projectTaken < k){
            while(!minHeap.isEmpty() && minHeap.peek()[1] <= w){
                maxHeap.offer(minHeap.poll()[0]);
            }
            if(maxHeap.isEmpty()){
                break;
            }
            w += maxHeap.poll();
            projectTaken++;
        }
        return w;
    }
}