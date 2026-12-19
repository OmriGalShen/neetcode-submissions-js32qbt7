class Solution {
    // time: O(E*V)
    // space: O(E+V) 
    public List<Boolean> checkIfPrerequisite(int numCourses, int[][] prerequisites, int[][] queries) {
            List<List<Integer>> depToCourses = new ArrayList<>(numCourses);
            List<Set<Integer>> courseToDep = new ArrayList<>(numCourses);
            for(int i = 0;i<numCourses;i++){
                depToCourses.add(new ArrayList<>());
                courseToDep.add(new HashSet<>());
            }
            int[] courseDepCount = new int[numCourses];
            for(int[] prerequisite:prerequisites){
                int a = prerequisite[0];
                int b = prerequisite[1];
                depToCourses.get(a).add(b);
                courseToDep.get(b).add(a);
                courseDepCount[b]++;
            }
            Queue<Integer> queue = new ArrayDeque<>();
            for(int i=0;i<numCourses;i++){
                if(courseDepCount[i] == 0){
                    queue.offer(i);
                }
            }
            while(!queue.isEmpty()){
                int course = queue.poll();
                Set<Integer> dep = courseToDep.get(course);
                for(int nei:depToCourses.get(course)){
                    courseDepCount[nei]--;
                    courseToDep.get(nei).addAll(dep);
                    if(courseDepCount[nei] == 0){
                        queue.offer(nei);
                    }
                }
            }

             List<Boolean> result = new ArrayList<>(queries.length);
             for(int i=0;i<queries.length;i++){
                int[] query = queries[i];
                int a = query[0];
                int b = query[1];
                result.add(courseToDep.get(b).contains(a));
             }
             return result;
    }
}