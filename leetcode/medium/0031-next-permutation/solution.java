class Solution {
    public void nextPermutation(int[] nums) {
        int pivot = -1;
        for(int i=0;i<nums.length-1;i++){
            if(nums[i]<nums[i+1]){
                pivot=i;
            }
        }
        if(pivot != -1){
            for(int i=nums.length-1;i>0;i--){
                if(nums[i]>nums[pivot]){
                    swap(nums,i,pivot);
                    break;
                }
            }
        }
        reverse(nums,pivot+1,nums.length-1);
    }
    private void swap(int[] nums,int left,int right){
        int temp = nums[left];
        nums[left]=nums[right];
        nums[right]=temp;
    }
    private void reverse(int[] nums,int left,int right){
        while(left<right){
            int temp = nums[left];
            nums[left]=nums[right];
            nums[right]=temp;
            left++;
            right--;
        }
    }
}