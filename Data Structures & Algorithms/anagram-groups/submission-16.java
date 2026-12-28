class Solution {
    // N - strs.length, K - max length of word length in strs
    // time: O(N*K)
    // space: O(N*K)
    public List<List<String>> groupAnagrams(String[] strs) {
        Map<String, List<String>> keyToGroup = new HashMap<>();
        for(String str:strs){
            int[] arr = new int[26];
            for(int i=0;i<str.length();i++){
                arr[str.charAt(i)-'a']++;
            }
            StringBuilder sb = new StringBuilder();
            for(int c:arr){
                sb.append(c).append(',');
            }
            String key = sb.toString();
            keyToGroup.computeIfAbsent(key, k->new ArrayList<>()).add(str);
        }
        return new ArrayList<>(keyToGroup.values());
    }
}
