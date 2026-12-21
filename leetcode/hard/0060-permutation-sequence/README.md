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
**Memory:** 42.7 MB (beats 7.95%)  
**Submitted:** 2026-12-21T03:14:27.985Z  

```java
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

```

---

[View on LeetCode](https://leetcode.com/problems/permutation-sequence/)