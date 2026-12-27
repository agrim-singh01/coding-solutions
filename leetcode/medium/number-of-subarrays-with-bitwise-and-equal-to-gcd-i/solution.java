class Solution {
    public long countSubarrays(int[] nums) {
        long count = 0;
        for(int i=0;i<nums.length;i++){
            int and = nums[i];
            int gcd = nums[i];
            for(int j=i;j<nums.length;j++){
                and=and & nums[j];
                gcd=gcds(gcd,nums[j]);
                if(and==gcd){
                    count++;
                }
            }
        }
        return count;
    }
    private int gcds(int a,int b){
        while(b>0){
            int temp = b;
            b=a%b;
            a=temp;
        }
        return a;
    }
}