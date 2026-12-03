class Solution {
    public boolean validTree(int n, int[][] edges) {
        if(edges.length != n - 1) return false;
        int[] par = new int[n];
        for(int i = 0; i < n; i++) par[i] = i;

        int components = n;
        for(int[] e: edges){
            int r1 = find(par, e[0]);
            int r2 = find(par, e[1]);
            if(r1 == r2) return false;
            par[r1] = r2;
            components--;
        }
        return components == 1;
    }

    int find(int[] par, int x){
        return par[x] != x ? par[x] = find(par, par[x]) : par[x];
    }
}
