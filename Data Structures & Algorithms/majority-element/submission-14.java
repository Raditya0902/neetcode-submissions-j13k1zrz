class Solution {
    public int majorityElement(int[] nums) {
        int count = 0;
        int n = Integer.MIN_VALUE;
        for(int num: nums){
            if(count == 0){
                n = num;
                count++;
            }else if(n == num) count++;
            else if(n != num) count--;
        }
        return n;
    }
}