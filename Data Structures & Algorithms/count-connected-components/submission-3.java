class Solution {
    public int countComponents(int n, int[][] edges) {
        int[] par = new int[n];
        int[] rank = new int[n];
        for(int i = 0; i < n; i++) par[i] = i;
        int components = n;
        for(int[]e: edges){
            if(union(par, rank, e[0], e[1])) components--;
        }
        return components;
    }

    boolean union(int[] par, int[] rank, int a, int b){
        int ra = find(par, a), rb = find(par, b);
        if(ra == rb) return false;
        if(rank[ra] > rank[rb]){
            par[rb] = ra;
        }else if(rank[rb] > rank[ra]){
            par[ra] = rb;
        }else{
            par[ra] = rb;
            rank[rb]++;
        }
        return true;
    }

    int find(int[] par, int x){
        if(par[x] != x){
            par[x] = find(par, par[x]);
        }
        return par[x];
    }
}
