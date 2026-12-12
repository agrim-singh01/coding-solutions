class Solution {
    public long maxProduct(int[] nums) {
        int num = 10*10*10*10*10;
        int max=nums[0];
        for(int i=0;i<nums.length;i++){
            if(max<nums[i]){
                max=nums[i];
            }
        }
        if(max>0){
            return max*(-num);
        }else{
            return max*(num);
        }
      //  return num;
    }
}