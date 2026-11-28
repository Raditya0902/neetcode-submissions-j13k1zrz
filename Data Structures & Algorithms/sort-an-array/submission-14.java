class Solution {
    public int[] sortArray(int[] nums) {
        mergeSort(nums, 0, nums.length - 1);
        return nums;
    }

    void mergeSort(int[] nums, int l, int h){
        if(l >= h) return;
        int mid = l + (h - l) / 2;
        mergeSort(nums, l, mid);
        mergeSort(nums, mid + 1, h);
        merge(nums, l, mid, h);
    }

    void merge(int[] nums, int l, int mid, int h){
        int left = l, right = mid + 1;
        int idx = 0;
        int[] temp = new int[h - l + 1];
        while(left <= mid && right <= h){
            if(nums[left] <= nums[right]){
                temp[idx++] = nums[left++];
            }else{
                temp[idx++] = nums[right++];
            }
        }
        
        while(left <= mid){temp[idx++] = nums[left++];}
        while(right <= h){temp[idx++] = nums[right++];}

        for(int i = 0; i < temp.length; i++){
            nums[i + l] = temp[i];
        }
    }
}