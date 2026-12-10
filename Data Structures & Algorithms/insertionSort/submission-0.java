// Definition for a pair
// class Pair {
//     int key;
//     String value;
//
//     Pair(int key, String value) {
//         this.key = key;
//         this.value = value;
//     }
// }
public class Solution {
    // time: O(N^2)
    // space: O(N^2)
    public List<List<Pair>> insertionSort(List<Pair> pairs) {
        List<List<Pair>> result = new ArrayList<>();
        for(int i=0;i<pairs.size();i++){
            for(int j=i-1;j>=0;j--){
                if(pairs.get(j+1).key < pairs.get(j).key){
                    swap(pairs, j+1, j);
                } else{
                    break;
                }
            }
            result.add(new ArrayList<>(pairs));
        }
        return result;
    }

    private void swap(List<Pair> list, int i, int j){
        Pair temp = list.get(i);
        list.set(i, list.get(j));
        list.set(j, temp);
    }
}
