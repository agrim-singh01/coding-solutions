class Solution {
    public int subarraySum(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int sum=0,count=0;
        for(int i=0;i<nums.length;i++){
            sum+=nums[i];
            if(sum==k){
                count++;
            }
            int target = sum - k;
            if(map.containsKey(target)){
                count+=map.get(target);
            }
            if(!map.containsKey(sum)){
                map.put(sum,i);
            }
        }
        return count;
    }
}