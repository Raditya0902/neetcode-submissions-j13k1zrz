class Solution {
    public int[] findRedundantConnection(int[][] edges) {
        int n = edges.length;
        int[] par = new int[n + 1];
        for(int i = 1; i <= n; i++) par[i] = i;

        for(int[] e: edges){
            int r1 = find(par, e[0]);
            int r2 = find(par, e[1]);
            if(r1 == r2) return e;
            par[r2] = r1;
        }
        return new int[0];
    }

    int find(int[] par, int x){
        return (par[x] != x) ? par[x] = find(par, par[x]) : par[x];
    }
}
