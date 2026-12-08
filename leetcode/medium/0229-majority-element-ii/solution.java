class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int comp = nums.length/3;
        HashMap<Integer,Integer> map = new HashMap<>();
        ArrayList<Integer> list = new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            if(list.contains(nums[i])){
                continue;
            }
            int count = map.getOrDefault(nums[i],0)+1;
            map.put(nums[i],count);
            if(count>comp){
                list.add(nums[i]);
            }
        }
        return list;
    }
}