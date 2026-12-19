class Solution {
    // time: O(E+V)
    // space: O(E+V)
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        List<Integer> result = new ArrayList<>(numCourses);
        int[] courseDepCount = new int[numCourses];
        List<List<Integer>> depToCourses = new ArrayList<>(numCourses);
        for(int i=0;i<numCourses;i++){
            depToCourses.add(new ArrayList<>());
        }
        for(int[] prerequisite: prerequisites){
            int a = prerequisite[0];
            int b= prerequisite[1];
            courseDepCount[a]++;
            depToCourses.get(b).add(a);
        }
        Queue<Integer> queue = new ArrayDeque<>();
        for(int i=0;i<numCourses;i++){
            if(courseDepCount[i] == 0){
                queue.offer(i);
            }
        }
        while(!queue.isEmpty()){
            int course = queue.poll();
            result.add(course);
            for(int nei:depToCourses.get(course)){
                courseDepCount[nei]--;
                if(courseDepCount[nei] == 0){
                    queue.offer(nei);
                }
            }
        }
        if(result.size() < numCourses){
            return new int[0];
        }
        int[] arr = new int[numCourses];
        for(int i=0;i<numCourses;i++){
            arr[i] = result.get(i);
        }
        return arr;
    }
}
