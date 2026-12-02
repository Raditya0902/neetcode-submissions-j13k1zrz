class Solution {
    public int openLock(String[] deadends, String target) {
        Set<String> dead = new HashSet<>(Arrays.asList(deadends));
        if(dead.contains("0000")) return -1;
        if(target.equals("0000")) return 0;
        Queue<String> q = new LinkedList<>();
        Set<String> vis = new HashSet<>();
        q.offer("0000");
        vis.add("0000");

        int steps = 0;
        
        while(!q.isEmpty()){
            steps++;
            int size = q.size();
            for(int s = 0; s < size; s++){
                String curr = q.poll();
                char[] chs = curr.toCharArray();
                for(int j = 0; j < 4; j++){
                    char ori = chs[j];
                    for(int del: new int[]{-1,1}){
                        chs[j] = (char)('0' + (ori - '0' + del + 10)%10);
                        String next = new String(chs);
                        if(next.equals(target)) return steps;
                        if(!dead.contains(next) && vis.add(next)){
                            q.offer(next);
                        }
                    }
                    chs[j] = ori;
                }
            }
        }
        
        return -1;
    }
}