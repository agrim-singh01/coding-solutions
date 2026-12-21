class Solution {
    public int kthGrammar(int n, int k) {
        int totalLength = powerOfTwo(n - 1);
        return solve(n, k, totalLength);
    }

    private int solve(int n, int k, int length) {
        if (n == 1) {
            return 0;
        }

        int mid = length / 2;

        if (k <= mid) {
            return solve(n - 1, k, mid);
        } else {
            int parentVal = solve(n - 1, k - mid, mid);
            return (parentVal == 0) ? 1 : 0;
        }
    }

    private int powerOfTwo(int exp) {
        if (exp == 0) {
            return 1;
        }
        return 2 * powerOfTwo(exp - 1);
    }
}
