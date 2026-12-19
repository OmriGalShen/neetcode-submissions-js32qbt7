class Solution {
    // T - total charcaters
    // time: O(T)
    // space: O(T)
    public String foreignDictionary(String[] words) {
        Map<Character, Set<Character>> adj = new HashMap<>();
        Set<Character> charSet = new HashSet<>();
        for(String word:words){
            for(char c:word.toCharArray()){
                charSet.add(c);
                adj.putIfAbsent(c, new HashSet<>());
            }
        }
        for(int i=1;i<words.length;i++){
            String w1 = words[i-1];
            String w2 = words[i];
            if(w1.equals(w2)){
                continue;
            }
            if(w1.length() > w2.length() && w1.substring(0, w2.length()).equals(w2)){
                return "";
            }
            int minLen = Math.min(w1.length(), w2.length());
            for(int j=0;j<minLen;j++){
                if(w1.charAt(j) != w2.charAt(j)){
                    adj.get(w2.charAt(j)).add(w1.charAt(j));
                    break;
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        Map<Character, Integer> state = new HashMap<>();
        for(char c:charSet){
            state.put(c, 0);
        }
        for(char c:charSet){
            if(state.get(c) == 0){
                if(dfs(c, adj, state, sb)){
                    return "";
                }
            }
        }

        if(sb.length() == charSet.size()){
            return sb.toString();
        } else{
            return "";
        }
    }

    private boolean dfs(char c, Map<Character, Set<Character>> adj, Map<Character, Integer> state, StringBuilder sb){
        if(state.get(c) == 2){
            return false;
        }
        if(state.get(c) == 1){
            return true;
        }
        state.put(c, 1);
        for(char nei: adj.get(c)){
            if(dfs(nei, adj, state, sb)){
                return true;
            }
        }
        sb.append(c);
        state.put(c, 2);
        return false;
    }
}
