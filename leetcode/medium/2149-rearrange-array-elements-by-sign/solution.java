class Solution {
    public int[] rearrangeArray(int[] nums) {
        ArrayList<Integer> list1 = new ArrayList<>();
        ArrayList<Integer> list2 = new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            if(nums[i] > 0){
                list1.add(nums[i]);
            }else{
                list2.add(nums[i]);
            }
        }
            int[] result = new int[nums.length];
            for(int i=0;i<list1.size();i++){
                result[i*2]=list1.get(i);
                result[i*2+1]=list2.get(i);
            }
           
            return result;

    }
}