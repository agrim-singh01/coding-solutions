class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        solve(candidates,new ArrayList<>(),res,target,0);
        return res;
    }
    private void solve(int[] arr,List<Integer> temp,List<List<Integer>> res,int k,int i){
        //base  case
        if(i==arr.length){
            if(k==0){
                res.add(new ArrayList<>(temp));
            }
            return;
        }
        /////////////////
        if(arr[i]<=k){
            temp.add(arr[i]);
            solve(arr,temp,res,k-arr[i],i);
            temp.remove(temp.size()-1);
        }
        solve(arr,temp,res,k,i+1);
    }
}