class Solution {
    public int findTargetSumWays(int[] nums, int target) {
      return solve(0, 0, nums, target);

    }
    int solve(int curr,int i,int[] arr,int target){
        if(i==arr.length){
            if(curr==target){
                return 1;
            }else{
                return 0;
            }
        }
        int add = solve(curr+arr[i],i+1,arr,target);
        int sub = solve(curr-arr[i],i+1,arr,target);
        return add+sub;
    }
}