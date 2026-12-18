class MyCalendar {
    private TreeSet<int[]> events = new TreeSet<>(Comparator.comparingInt(e -> e[0]));
    
    // time: O(log(N))
    // space: O(1)
    public boolean book(int startTime, int endTime) {
        int[] event = new int[]{startTime, endTime};
        int[] prevEvent = events.floor(event);
        int[] nextEvent = events.ceiling(event);

        if((prevEvent == null || prevEvent[1] <= startTime) && (nextEvent == null || nextEvent[0] >= endTime)){
            events.add(event);
            return true;
        } else{
            return false;
        }
    }
}

/**
 * Your MyCalendar object will be instantiated and called as such:
 * MyCalendar obj = new MyCalendar();
 * boolean param_1 = obj.book(startTime,endTime);
 */