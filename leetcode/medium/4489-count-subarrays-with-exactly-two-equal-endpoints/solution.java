class Solution {
    public int countSubarrays(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int total=0;
        for(int num : nums){
            if(map.containsKey(num)){
                total++;
            }
            map.put(num,map.getOrDefault(num,0)+1);
        }
        return total;
    }
}