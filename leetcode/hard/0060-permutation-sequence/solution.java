class Solution {
    String ans = "";

    public String getPermutation(int n, int k) {
        ArrayList<Integer> arr = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            arr.add(i + 1);
        }

        int fact = 1;
        for (int i = 1; i < n; i++) {
            fact *= i;
        }

        k = k - 1;
        helper(arr, k, fact);
        return ans;
    }

    public void helper(ArrayList<Integer> arr, int k, int fact) {
        if (arr.size() == 1) {
            ans += arr.get(0);
            return;
        }

        ans += arr.get(k / fact);
        arr.remove(k / fact);
        k = k % fact;
        fact = fact / arr.size();

        helper(arr, k, fact);
    }
}
