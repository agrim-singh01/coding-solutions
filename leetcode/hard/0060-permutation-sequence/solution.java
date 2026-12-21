class Solution {
    public String getPermutation(int n, int k) {
        ArrayList<Integer> nums = new ArrayList<>();
        int fact = 1;

        for (int i = 1; i < n; i++) {
            fact *= i;
            nums.add(i);
        }
        nums.add(n);

        return helper(nums, k - 1, fact);
    }

    private String helper(ArrayList<Integer> nums, int k, int fact) {
        if (nums.size() == 1) {
            return String.valueOf(nums.get(0));
        }

        int idx = k / fact;
        int picked = nums.remove(idx);

        return picked + helper(nums, k % fact, fact / nums.size());
    }
}
