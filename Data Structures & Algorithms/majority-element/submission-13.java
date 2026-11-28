class Solution {
    public int majorityElement(int[] nums) {
        int count = 0;
        int n1 = Integer.MIN_VALUE;
        for(int n: nums){
            if(n1 == n){
                count++;
            }else if(count == 0){
                n1 = n;
                count++;
            }else{
                count--;
            }
        }
        return n1;
    }
}