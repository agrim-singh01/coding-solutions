class Solution {
    public List<List<Integer>> permute(int[] nums) {
        List<List<Integer>> answer = new ArrayList<>();
        solve(0, nums, answer);
        return answer;
    }

    private void solve(int pos, int[] arr, List<List<Integer>> answer) {
        if (pos == arr.length) {
            List<Integer> current = new ArrayList<>();
            for (int i = 0; i < arr.length; i++) {
                current.add(arr[i]);
            }
            answer.add(current);
            return;
        }

        for (int i = pos; i < arr.length; i++) {
            swap(arr, i, pos);
            solve(pos + 1, arr, answer);
            swap(arr, i, pos);
        }
    }

    private void swap(int[] nums, int i, int j) {
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }
}
