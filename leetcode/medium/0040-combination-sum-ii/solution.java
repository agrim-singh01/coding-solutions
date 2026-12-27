class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidiates);
        Set<List<Integer>> res = new HashSet<>();
        solve(0,0,candidates,target,new ArrayList<>(),res);
        return new ArrayList<>(res);
    }
    private void solve(int i,int sum,int[] arr,int target,List<Integer> curr,Set<List<Integer>> res){
        //base case
        if(i==arr.length){
            if(target == 0){
                res.add(new ArrayList<>(curr));
            }
            return;
        }
        if(arr[i]<=target){
            curr.add(arr[i]);
            solve(i+1,sum,arr,target-arr[i],curr,res);
            //backtrack
            curr.remove(curr.size()-1);
        }
        solve(i+1,sum,arr,target,curr,res);

    }
}