class Solution {
    public boolean isHappy(int n) {
        Set<Integer> set = new HashSet<>();
        int copy = n;
        while(true){
            int sum = 0;
            while(copy != 0){
                int num = copy % 10;
                copy /= 10;
                sum += num * num;
            }
            if(sum == 1) return true;
            if(set.contains(sum)) return false;
            set.add(sum);
            copy = sum;
        }
    }
}
