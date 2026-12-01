class Solution {
    public int longestConsecutive(int[] nums) {
      int count = 1;
      int max = 1;
      Set<Integer> set = new HashSet<>();
      for(int num : nums){
        set.add(num);
      } 
      for(int num  : set){
        if(set.contains(num-1)){
            continue;
        }else{
            int curr = num;
    while((set.contains(curr+1))) {

     curr++;
    count++;
   

}
        if(max<count){
    max=count;
}else{
    max=1;
}
}

        }

       
      return max;
    }
}