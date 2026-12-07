class Solution {
    public void moveZeroes(int[] nums) {
    
        int k = 0;
        for(int i=0;i<nums.length;i++){
            if(nums[i]!=0){
                // nums[k]=nums[i];
                // k++;
                int temp = nums[k];
                nums[k]=nums[i];
                nums[i]=temp;
                k++;
            }
        }
        // while(k<nums.length){
        //     nums[k]=0;
        //     k++;
        // }
     
    }
}