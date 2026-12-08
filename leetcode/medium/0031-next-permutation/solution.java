class Solution {
    public void nextPermutation(int[] nums) {
      int pivot = 0,sum=0,left=0;
      for(int num : nums){
        sum+=num;
      }
      for(int i=0;i<nums.length;i++){
        int right=0;
        right=sum-left-nums[i];
        if(left==right){
            pivot=i;
        }
        left+=nums[i];
        for(int j=nums.length-1;j>pivot;j--){
            if(nums[pivot]<nums[j]){
                swap(nums,pivot,j);
                break;
            }int lefts=j+1;
        int rights=nums.length-1;
        reverse(nums,lefts,rights);
        }
        

      }
        
    }
    private void swap(int[] nums,int pivot,int sec){
        int temp = nums[pivot];
        nums[pivot]=nums[sec];
        nums[sec]=temp;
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