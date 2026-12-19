class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        int res = 0;
        for(int num: nums){
            set.add(num);
        }

        for(int it: set){
            if(set.contains(it-1)) continue;
            int x = it, count = 0;
            while(set.contains(x)){
                x++;
                count++;
            }
            res = Math.max(res, count);
        }
        return res;
    }
}
