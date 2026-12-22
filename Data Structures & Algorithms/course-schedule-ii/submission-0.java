class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
        
        // index = course, and list = courses that it unlocks
        List<List<Integer>> coursesToUnlock = new ArrayList<>();
        
        // index = course , value = courses left to take before its unlocked
        int[] prerequisite = new int[numCourses];
        
        for(int i = 0; i < numCourses; i++){
            coursesToUnlock.add(new ArrayList<>());
        }

        
        for(int[] pre : prerequisites){
            int course = pre[0];
            int prereq = pre[1];
            
            coursesToUnlock.get(prereq).add(course);
            prerequisite[course]++;
            
        }
        
        Queue<Integer> queue =  new ArrayDeque<>();
        
        int[] order = new int[numCourses];
        int index = 0;
        
        for(int i = 0; i < numCourses; i ++){
            if(prerequisite[i] == 0){
                queue.offer(i);
            }
        }
        
        while(!queue.isEmpty()){
            int course = queue.poll();
            order[index] = course;
            index++;
            
            for(int c : coursesToUnlock.get(course)){
                prerequisite[c]--;
                
                if(prerequisite[c] == 0){
                    queue.offer(c);
                }
            }
        }
        
        return index == numCourses ? order : new int[]{};
    }
}
