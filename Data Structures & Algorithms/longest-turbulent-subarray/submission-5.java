class Solution {
    // time: O(N)
    // space: O(1)
    public int maxTurbulenceSize(int[] arr) {
        int sign = 0; // 0 - =, 1 - >, -1 - <
        int maxLen = 1;
        int l=0;
        for(int r=1;r<arr.length;r++){
            int currSign = Integer.compare(arr[r], arr[r-1]);
            
            if(currSign == 0){
                l = r;
            } else if(sign == currSign){
                l = r-1;
            }

            sign = currSign;
            maxLen = Math.max(maxLen, r-l+1);
        }

        return maxLen; 
    }
}