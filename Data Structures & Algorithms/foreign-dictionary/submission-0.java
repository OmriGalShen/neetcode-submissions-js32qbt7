class Solution {
    // time:
    // space:
    public String foreignDictionary(String[] words) {
        Map<Character, Set<Character>> adj = new HashMap<>();
        Map<Character, Integer> charToDepCount = new HashMap<>();
        Set<Character> charSet = new HashSet<>();
        for(String word:words){
            for(char c:word.toCharArray()){
                charSet.add(c);
            }
        } 
        for(int i=1;i<words.length;i++){
            String w1 = words[i-1];
            String w2 = words[i];
            int len = Math.min(w1.length(), w2.length());
            if(w1.equals(w2)){
                continue;
            }
            if(w1.length() > w2.length() && w1.substring(0, w2.length()).equals(w2)){
                return "";
            }
            for(int j=0;j<len;j++){
                if(w1.charAt(j) != w2.charAt(j)){
                    adj.computeIfAbsent(w1.charAt(j), k -> new HashSet<>()).add(w2.charAt(j));
                    break;
                }
            }
        }
        for(char c1:adj.keySet()){
            for(char c2: adj.get(c1)){
                charToDepCount.put(c2, charToDepCount.getOrDefault(c2,0)+1);
            }
        }
        Queue<Character> queue = new ArrayDeque<>();
        for(char c:charSet){
            if(!charToDepCount.containsKey(c)){
                queue.offer(c);
            }
        }
        StringBuilder sb = new StringBuilder();
        while(!queue.isEmpty()){
            char c = queue.poll();
            sb.append(c);
            for(char c2:adj.getOrDefault(c, new HashSet<>())){
                charToDepCount.put(c2, charToDepCount.getOrDefault(c2, 0) - 1);
                if(charToDepCount.get(c2) == 0){
                    queue.offer(c2);
                }
            }
        }
        return (sb.length() == charSet.size()) ? sb.toString() : "";
    }
}
