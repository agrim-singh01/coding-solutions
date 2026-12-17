class Solution {
    static ArrayList<Integer> leaders(int arr[]) {
        int max=Integer.MIN_VALUE;
        ArrayList<Integer> res = new ArrayList<>();
        for(int i= arr.length-1;i>=0;i--){
            if(arr[i]>=max){
                res.add(arr[i]);
                max=arr[i];
            }
        }
        Collections.reverse(res);
        return res;
        
    }
}
