class Solution {
    public int maxProfit(int[] prices) {
        int bp = Integer.MAX_VALUE;
        int total = 0;
        for(int p: prices){
            if(bp > p){
                bp = p;
            }else{
                total += p - bp;
                bp = p;
            }
        }
        return total;
    }
}