/**
 * Definition of Interval:
 * public class Interval {
 *     public int start, end;
 *     public Interval(int start, int end) {
 *         this.start = start;
 *         this.end = end;
 *     }
 * }
 */

class Solution {
    // time: O(N*log(N))
    // space: O(1)
    public int minMeetingRooms(List<Interval> intervals) {
        if(intervals == null || intervals.size() == 0){
            return 0;
        }
        int result = 1;
        Collections.sort(intervals, Comparator.comparingInt(i -> i.start));
        Queue<Interval> minHeap = new PriorityQueue<>(Comparator.comparingInt(i -> i.end));
        for(int i=0;i<intervals.size();i++){
            Interval currInterval = intervals.get(i);
            while(!minHeap.isEmpty() && minHeap.peek().end <= currInterval.start){
                minHeap.poll();
            }
            minHeap.offer(currInterval);
            result = Math.max(result, minHeap.size());
        }
        return result;
    }
}
