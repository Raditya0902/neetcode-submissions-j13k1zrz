class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int c1 = 0, c2 = 0;
        int n1 = Integer.MIN_VALUE, n2 = Integer.MIN_VALUE;

        for(int x: nums){
            if(n1 == x) c1++;
            else if(n2 == x) c2++;
            else if(c1 == 0){
                c1++;
                n1 = x;
            }else if(c2 == 0){
                c2++;
                n2 = x;
            }else{
                c1--;
                c2--;
            }
        }

        c1 = c2 = 0;
        int len = nums.length / 3;
        for(int x: nums){
            if(x == n1) c1++;
            if(x == n2) c2++;
        }
        List<Integer> res = new ArrayList<>();
        if(c1 > len) res.add(n1);
        if(c2 > len) res.add(n2);

        return res;
    }
}