class Solution {
    public List<Integer> majorityElement(int[] nums) {
        ArrayList<Integer> list = new ArrayList<>();
        
        int comp = nums.length/3;
       
        
        for(int i=0;i<nums.length;i++){
            int count = 0;
            if(list.contains(nums[i])){
               continue;
            }
            for(int j=i;j<nums.length;j++){
                if(nums[i]==nums[j]){
                    count++;
                }
            }
            if(count>comp){
                list.add(nums[i]);
            }
        }
        
        return list;
    }
}