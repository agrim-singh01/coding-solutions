# Permutation Sequence

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

The set `[1, 2, 3,..., n]` contains a total of `n!` unique permutations.

By listing and labeling all of the permutations in order, we get the following sequence for `n = 3`:

- `"123"`
- `"132"`
- `"213"`
- `"231"`
- `"312"`
- `"321"`

Given `n` and `k`, return the `kth` permutation sequence.

 

Original
Java
 **Example 1:** 

```
Input: n = 3, k = 3
Output: "213"

```

 **Example 2:** 

```
Input: n = 4, k = 9
Output: "2314"

```

 **Example 3:** 

```
Input: n = 3, k = 1
Output: "123"

```

 

 **Constraints:** 

- `1 <= n <= 9`
- `1 <= k <= n!`

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 63.09%)  
**Memory:** 42.4 MB (beats 35.03%)  
**Submitted:** 2026-12-21T03:05:01.773Z  

```java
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

```

---

[View on LeetCode](https://leetcode.com/problems/permutation-sequence/)