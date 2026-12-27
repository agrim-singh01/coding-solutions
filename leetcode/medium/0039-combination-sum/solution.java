class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        solve(0,0,candidates,target,new ArrayList<>(),res);
        return res;
    }
    private void solve(int i,int sum,int[] arr,int target,List<Integer> curr,List<List<Integer>> res){
        //base case
        if(i==arr.length){
            if(target == 0){
                res.add(new ArrayList<>(curr));
            }
            return;
        }
        if(arr[i]<=target){
            curr.add(arr[i]);
            solve(i,sum,arr,target-arr[i],curr,res);
            //backtrack
            curr.remove(curr.size()-1);
        }
        solve(i+1,sum,arr,target,curr,res);

    }
}