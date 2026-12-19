class Solution {
    public int countSubarrays(int[] nums) {
        int count = 1;
        int sub=0;
        for(int i=0;i<nums.length;i++){
            for(int j=i+1;j<nums.length;j++){
                if(nums[i] == nums[j]){
                    count++;
                }
                if(count==2){
                    sub++;
                   break;
                }
            }
        }
        return count;
    }
}