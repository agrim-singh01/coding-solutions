class Solution {
    public int[] rearrangeArray(int[] nums) {
        int[] result = new int[nums.length];
        int a = 0;
        int b = 1;
         for(int i=0;i<nums.length;i++){
             if(nums[i]>0){
                 result[a]=nums[i];
                 a+=2;
             }else{
                 result[b]=nums[i];
                 b+=2;
             }
         }
         return result;
        
    }
}