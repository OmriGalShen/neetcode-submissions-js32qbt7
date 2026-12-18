class MedianFinder {
    private final Queue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
    private final Queue<Integer> minHeap = new PriorityQueue<>();

    // time: O(log(N))
    public void addNum(int num) {
        if(maxHeap.isEmpty() || num <= maxHeap.peek()){
            maxHeap.offer(num);
        } else{
            minHeap.offer(num);
        }
        if(maxHeap.size() - minHeap.size() > 1){
            minHeap.offer(maxHeap.poll());
        } else if(minHeap.size() - maxHeap.size() > 1){
            maxHeap.offer(minHeap.poll());
        }
    }

    // time: O(log(N))
    public double findMedian() {
        if (maxHeap.size() == minHeap.size()) {
            return (maxHeap.peek() + minHeap.peek()) / 2.0;
        } else if(maxHeap.size() - minHeap.size() == 1){
            return maxHeap.peek();
        } else{
            return minHeap.peek();
        }
    }
}
