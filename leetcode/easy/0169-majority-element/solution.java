class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int comp = nums.length/2;
        for(int num : nums){
            // if(map.containsKey(num)){
            //     map.put(num,map.getOrDefault(num,0)+1);
            // }else {
            //     map.put(num, 1);
            // }
        //     if(map.get(num) > comp){
        //     return num;
        // }
        int count = map.getOrDefault(num,0)+1;
        if(count>comp){
            return num;
        }
        map.put(num,count);
        }
        return -1;
    }
}