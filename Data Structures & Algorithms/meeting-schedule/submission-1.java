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
    // [(10,15),(20,25),(12,17)]
    // [(10,15),(12,17), (20,25),]
    public boolean canAttendMeetings(List<Interval> intervals) {
        Collections.sort(intervals, Comparator.comparingInt(i -> i.start));
        for(int i=1;i<intervals.size();i++){
            Interval prev = intervals.get(i-1);
            Interval curr = intervals.get(i);
            if(curr.start < prev.end){
                return false;
            }
        }
        return true;
    }
}
