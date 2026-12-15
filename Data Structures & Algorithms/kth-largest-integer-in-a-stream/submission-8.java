class KthLargest {
    private Queue<Integer> minHeap;
    private int k;

    public KthLargest(int k, int[] nums) {
        this.k = k;
        this.minHeap = new PriorityQueue<>();
        for (int num : nums) {
            push(num);
        }
    }

    public int add(int val) {
        push(val);
        return minHeap.peek();
    }

    private void push(int num) {
        minHeap.offer(num);
        if (minHeap.size() == k + 1) {
            minHeap.poll();
        }
    }
}
