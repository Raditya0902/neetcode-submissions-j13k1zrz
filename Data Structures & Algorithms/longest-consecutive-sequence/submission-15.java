class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for(int n: nums) set.add(n);
        int max = 0;
        for(int x: set){
            if(set.contains(x-1)) continue;
            int curr = 1;
            while(set.contains(x+1)){
                curr++;
                x++;
            }
            if(max < curr) max = curr;
        }
        return max;
    }
}
