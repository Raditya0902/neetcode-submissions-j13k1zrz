class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> res = new ArrayList<>();
        int n = nums.length; 
        int n1 = Integer.MIN_VALUE, n2 = Integer.MIN_VALUE;
        int c1 = 0, c2 = 0;
        for(int num: nums){
            if(n1 == num) c1++;
            else if(n2 == num) c2++;
            else if(c1 == 0){
                n1 = num;
                c1++;
            }else if(c2 == 0){
                n2 = num;
                c2++;
            }else{
                c1--;
                c2--;
            }
        }
        
        c1 = c2 = 0;
        
        for(int num: nums){
            if(n1 == num) c1++;
            else if(n2 == num) c2++;
        }

        if(c1 > n/3) res.add(n1);
        if(c2 > n/3) res.add(n2);
        return res;
    }
}