class Solution {
    public List<List<Integer>> subsetsWithDup(int[] nums) {
     Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();
        solve(0,new ArrayList<>(),res,nums);
        return res;
    }
    private void solve(int i,List<Integer> curr,List<List<Integer>> res,int arr[]){
        //base-case
        if(i == arr.length){
            res.add(new ArrayList<>(curr));
            return;
        }
        curr.add(arr[i]);
        solve(i+1,curr,res,arr);
        curr.remove(curr.size()-1);
         while (i + 1 < arr.length && arr[i] == arr[i + 1]) {
            i++;
        }
        solve(i+1,curr,res,arr);
    }
}
    
