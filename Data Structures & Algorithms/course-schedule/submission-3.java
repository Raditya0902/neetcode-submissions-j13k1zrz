class Solution {
    public boolean canFinish(int numCourses, int[][] prerequisites) {
        List<List<Integer>> adj = new ArrayList<>();
        int[] indegree = new int[numCourses];
        for(int i = 0; i < numCourses; i++){
            adj.add(new ArrayList<>());
        }

        for(int[] p: prerequisites){
            int course = p[0], pre = p[1];
            adj.get(pre).add(course);
            indegree[course]++;
        }

        Queue<Integer> q = new LinkedList<>();

        for(int i = 0; i < numCourses; i++){
            if(indegree[i] == 0) q.offer(i);
        }
        
        int vis = 0;
        while(!q.isEmpty()){
            int curr = q.poll();
            vis++;
            for(int nei: adj.get(curr)){
                indegree[nei]--;
                if(indegree[nei] == 0) q.offer(nei);
            }
        }

        return vis == numCourses;
    }
}
