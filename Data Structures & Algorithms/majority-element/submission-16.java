class Solution {
    public int majorityElement(int[] nums) {
        int count = 0;
        int n = Integer.MIN_VALUE;
        for(int num: nums){
            if(n == num){
                count++;
            }else if(count == 0){
                count++;
                n = num;
            }else{
                count--;
            }
        }
        return n;
    }
}