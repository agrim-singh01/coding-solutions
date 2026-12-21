import java.util.ArrayList;
import java.util.List;

class Solution {
    public String getPermutation(int n, int k) {
        List<Integer> arr = new ArrayList<>();
        int fact = 1;
        
        // Build the list [1, 2, ..., n] and compute (n - 1)!
        for (int i = 1; i < n; i++) {
            fact *= i;
            arr.add(i);
        }
        arr.add(n);
        
        StringBuilder ans = new StringBuilder();
        k = k - 1; // Convert to 0-based indexing
        
        while (true) {
            int index = k / fact;
            ans.append(arr.get(index));
            arr.remove(index);
            
            if (arr.isEmpty()) {
                break;
            }
            
            k = k % fact;
            fact = fact / arr.size();
        }
        
        return ans.toString();
    }
}
