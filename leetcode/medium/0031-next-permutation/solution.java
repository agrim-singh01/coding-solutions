class Solution {
    public void nextPermutation(int[] nums) {
        int n = nums.length;
        int pivot = -1;
        for(int i=nums.length-2;i>=0;i--){
            if(nums[i]<nums[i+1]){
                pivot=i;
                break;
            }
        }
        if(pivot != -1){
            for(int i=n-1;i>0;i--){
                if(nums[i]>nums[pivot]){
                    swap(nums,i,pivot);
                    break;
                }
            }

        }
        reverse(nums,pivot+1,n-1);
        
    }
    private void swap(int[] nums,int left,int right){
        int temp = nums[left];
        nums[left]=nums[right];
        nums[right]=temp;
    }
    private void reverse(int[] nums,int left,int right){
        while(left<right){
            int temp=nums[left];
            nums[left]=nums[right];
            nums[right]=temp;
            left++;
            right--;
        }
    }
}