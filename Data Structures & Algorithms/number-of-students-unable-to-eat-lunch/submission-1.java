class Solution {
    // time: O(N^2)
    // space: O(N)
    public int countStudents(int[] students, int[] sandwiches) {
        int oneCount = 0, zeroCount = 0;
        for (int student : students) {
            if (student == 0) {
                zeroCount++;
            } else {
                oneCount++;
            }
        }
        int i = 0;
        while (i < sandwiches.length) {
            if (sandwiches[i] == 0) {
                if (zeroCount == 0) {
                    break;
                } else {
                    zeroCount--;
                }
            } else {
                if (oneCount == 0) {
                    break;
                } else {
                    oneCount--;
                }
            }
            i++;
        }
        return sandwiches.length - i;
    }
}