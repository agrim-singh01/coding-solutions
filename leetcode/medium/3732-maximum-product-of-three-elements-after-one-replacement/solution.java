class Solution {
    public long maxProduct(int[] nums) {
        long largest = -1;
        long secondLargest = -1;
        for(int i=0;i<nums.length;i++){
            long num = Math.abs((long) nums[i]);
            if(largest<num){
                secondLargest=largest;
                largest=num;
            } else if(secondLargest < num){
                secondLargest=num;
            }
        }
        return largest*secondLargest*100000L;
    }
}