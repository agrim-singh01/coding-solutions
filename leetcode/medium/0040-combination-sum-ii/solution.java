class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> res = new ArrayList<>();
        solve(0,target,candidates,new ArrayList<>(),res);
        return res;
    }
    private void solve(int idx,int target,int[] arr,List<Integer> curr,List<List<Integer>> res){
        //base case;
        if(target == 0){
            res.add(new ArrayList<>(curr));
            return;
        }
       //for-loop
       for(int i = idx;i<arr.length;i++){
        if(arr[i]>target){
            break;
        }
        if(i>idx && arr[i-1]==arr[i]){
            continue;
        }
        curr.add(arr[i]);
        solve(i+1,target-arr[i],arr,curr,res);
        curr.remove(curr.size()-1);
       }
    }
}