class Solution {
    public void sortColors(int[] nums) {
        int low=0,mid=0,high=nums.length-1;
        while(mid<=high){
        if(nums[mid]==0){
            swap(nums,low,mid);
            low++;
            mid++;
        }else if(nums[mid]==1){
            mid++;
        }else if(nums[mid]==2){
            swap(nums,high,mid);
            high--;
        }
        }
    }
    private void swap(int[] nums,int low,int mid){
            int temp = nums[mid];
            nums[mid]=nums[low];
            nums[low]=temp;
    }
}