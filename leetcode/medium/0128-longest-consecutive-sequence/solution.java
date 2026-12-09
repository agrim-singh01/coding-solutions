class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        if(nums.length == 0){
            return 0;
        }
        int max=1;
        for(int num : nums){
            set.add(num);
        }
        for(int num : set){
            if(set.contains(num-1)){
                continue;
            }else{
                int count=1;
                int curr = num;
                while(set.contains(curr+1)){
                     count++;
                    curr++;
                   
                }
                if(count>max){
                    max=count;
                }
            }
        }
        return max;
    }
}