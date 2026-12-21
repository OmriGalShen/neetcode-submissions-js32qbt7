class TimeMap {
    record Val(String value, int timestamp){};

    private Map<String, List<Val>> map = new HashMap<>();
    
    public void set(String key, String value, int timestamp) {
        map.computeIfAbsent(key, k -> new ArrayList<>()).add(new Val(value, timestamp));
    }
    
    public String get(String key, int timestamp) {
        List<Val> list = map.get(key);
        if(list == null){
            return "";
        }
        int l = 0, r = list.size()-1;
        while(l <= r){
            int m = l + (r-l)/2;
            Val v = list.get(m);
            if(v.timestamp == timestamp){
                return v.value();
            }
            else if(v.timestamp <= timestamp){
                l = m+1;
            } else{
                r = m-1;
            }
        } 
        return (r == -1)? "" : list.get(r).value;
        
    }
}
