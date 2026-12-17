class Solution {
    public int[] sortArray(int[] nums) {
        int n = nums.length;
        mergeSort(0, n - 1, nums);
        return nums;
    }

    void mergeSort(int l, int h, int[] nums){
        if(l >= h) return;
        int mid = l + (h - l) / 2;
        mergeSort(l, mid, nums);
        mergeSort(mid + 1, h, nums);
        merge(l, mid, h, nums);
    }

    void merge(int l, int mid, int h, int[] nums){
        int left = l, right = mid + 1, idx = 0;
        int[] temp = new int[h - l + 1];
        while(left <= mid && right <= h){
            if(nums[left] <= nums[right]){
                temp[idx++] = nums[left++];
            }else{
                temp[idx++] = nums[right++];
            }
        }

        while(left <= mid){
            temp[idx++] = nums[left++];
        }

        while(right <= h){
            temp[idx++] = nums[right++];
        }
        
        for(int i = 0; i < idx; i++){
            nums[i + l] = temp[i];
        }
    }
}