class Solution {
    public int searchInsert(int[] nums, int target) {
        int l = 0, h = nums.length - 1;
        int res = -1;
        while(l <= h){
            int mid = l + (h - l) / 2;
            if(nums[mid] == target) return mid;
            else if(nums[mid] > target){
                h = mid - 1;
            }else{
                res = mid;
                l = mid + 1;
            }
        }
        return res + 1;
    }
}