class Solution {
    public List<Integer> majorityElement(int[] nums) {
        ArrayList<Integer> list = new ArrayList<>();
        int c1=0,c2=0,co1=0,co2=0;
        for(int num : nums){
            if(num == c1){
                co1++;
            }else if(num == c2){
                co2++;
            }else if(co1 == 0){
                c1=num;
                co1=1;
            }else if(co2 == 0){
                c2 = num;
                co2 = 1;
            }else{
                co1--;
                co2--;
            }
        }
        co1=0;co2=0;
        for(int num : nums){
           
            if(c1 == num){
                co1++;
            }
             if(c2 == num){
                co2++;
            }
           
        }
         if(co1>nums.length/3){
                list.add(c1);
            }
             if(co2>nums.length/3 && c1 != c2){
                list.add(c2);
            }
        return list;
    }
}