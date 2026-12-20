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
    // space: O(N)
    public int minMeetingRooms(List<Interval> intervals) {
        if(intervals == null || intervals.size() == 0){
            return 0;
        }
        int result = 1;
        Collections.sort(intervals, Comparator.comparingInt(i -> i.start));
        Queue<Integer> minHeap = new PriorityQueue<>();
        for(int i=0;i<intervals.size();i++){
            Interval currInterval = intervals.get(i);
            while(!minHeap.isEmpty() && minHeap.peek() <= currInterval.start){
                minHeap.poll();
            }
            minHeap.offer(currInterval.end);
            result = Math.max(result, minHeap.size());
        }
        return result;
    }
}
