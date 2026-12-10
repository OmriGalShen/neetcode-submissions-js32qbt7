// Definition for a pair.
// class Pair {
//     int key;
//     String value;
//
//     public Pair(int key, String value) {
//         this.key = key;
//         this.value = value;
//     }
// }
class Solution {
    private Random rand = new Random();

    // time: avg O(N*log(N)), worse O(N^2)
    // space: avg O(log(N)) worse O(N)
    public List<Pair> quickSort(List<Pair> pairs) {
        quickSort(pairs, 0, pairs.size()-1);
        return pairs;
    }

    private void quickSort(List<Pair> pairs, int l, int r){
        if(r <= l){
            return;
        }
        int pivot = partition(pairs, l, r);
        quickSort(pairs, l, pivot-1);
        quickSort(pairs, pivot+1, r);
    }

    private int partition(List<Pair> pairs, int l, int r){
        int i = l;
        for(int j=l;j<r;j++){
            if(pairs.get(j).key < pairs.get(r).key){
                swap(pairs, i, j);
                i++;
            }
        }
        swap(pairs, i, r);
        return i;
    }

    private void swap(List<Pair> pairs, int l, int r){
        Pair temp = pairs.get(l);
        pairs.set(l, pairs.get(r));
        pairs.set(r, temp);
    }
}
