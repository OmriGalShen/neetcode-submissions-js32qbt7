class Solution {
    // time: O(log(N+M))
    // space: O(1)
    public boolean searchMatrix(int[][] matrix, int target) {
        int n = matrix.length;
        int m = matrix[0].length;
        int l = 0, r = n*m-1;
        while(l <= r){
            int mid = l + (r-l)/2;
            int row = mid / m;
            int col = mid % m;
            int val = matrix[row][col];
            if(val > target){
                r = mid-1;
            } else if(val < target){
                l = mid+1;
            } else{
                return true;
            }
        }
        return false;
    }
}
