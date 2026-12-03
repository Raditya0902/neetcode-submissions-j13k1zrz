class Solution {
    public List<Boolean> checkIfPrerequisite(int numCourses, int[][] prerequisites, int[][] queries) {
        List<List<Integer>> adj = new ArrayList<>();
        int[] indegree = new int[numCourses];
        boolean[][] reachable = new boolean[numCourses][numCourses];

        for(int i = 0; i < numCourses; i++){
            adj.add(new ArrayList<>());
        }

        for(int[] pre: prerequisites){
            adj.get(pre[0]).add(pre[1]);
            indegree[pre[1]]++;
            reachable[pre[0]][pre[1]] = true;
        }

        Queue<Integer> q = new LinkedList<>();
        for(int i = 0; i < numCourses; i++){
            if(indegree[i] == 0) q.offer(i);
        }

        while(!q.isEmpty()){
            int curr = q.poll();
            for(int nei: adj.get(curr)){
                for(int k = 0; k < numCourses; k++){
                    if(reachable[k][curr]) reachable[k][nei] = true;
                }
                if(--indegree[nei] == 0) q.offer(nei);
            }
        }
        
        List<Boolean> res = new ArrayList<>();
        for(int[] que: queries){
            if(reachable[que[0]][que[1]]) res.add(true);
            else res.add(false);
        }
        return res;
    }
}