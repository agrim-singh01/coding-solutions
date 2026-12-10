class Solution {
    public boolean checkSubarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int sum=0;
        for(int i=0;i<nums.length;i++){
           sum = (sum + nums[i]) % k;
            if(sum == 0 && i >=1){
                return true;
            }
            if(map.containsKey(sum)){
                int len = i - map.get(sum);
                if(len>=2) return true;
            }else{
                map.put(sum,i);
            }
        }
        return false;
    }
}