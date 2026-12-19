class Solution {
    // Kahn's algo
    // time: O(E+V)
    // space: O(E+V)
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> depToCourse = new ArrayList<>(numCourses);
        int[] courseDepCount = new int[numCourses];
        for(int i=0;i<numCourses;i++){
            depToCourse.add(new ArrayList<>());
        }
        for(int[] prerequisite:prerequisites){
            int a = prerequisite[0];
            int b = prerequisite[1];
            depToCourse.get(b).add(a);
            courseDepCount[a]++;
        }
        Queue<Integer> queue = new ArrayDeque<>();
        int courseTaken = 0;
        for(int i=0;i<numCourses;i++){
            if(courseDepCount[i] == 0){
                queue.offer(i);
                courseTaken++;
            }
        }
        while(!queue.isEmpty()){
            int course = queue.poll();
            for(int nei:depToCourse.get(course)){
                courseDepCount[nei]--;
                if(courseDepCount[nei] == 0){
                    courseTaken++;
                    queue.offer(nei);
                }
            }
        }
        return courseTaken == numCourses;
    }

}
