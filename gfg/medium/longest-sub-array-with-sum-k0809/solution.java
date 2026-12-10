class Solution {
    public int longestSubarray(int[] arr, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int sum=0;
        int max=0;
        for(int i=0;i<arr.length;i++){
            sum+=arr[i];
            int target = sum - k;
            if(map.containsKey(target)){
                int len = i - map.get(target);
                max = Math.max(max,len);
            }
            if(sum == k){
                max=Math.max(max,i+1);
            }
            if(!map.containsKey(sum)){
                map.put(sum,i);
            }
        }
        return max;
    }
}
