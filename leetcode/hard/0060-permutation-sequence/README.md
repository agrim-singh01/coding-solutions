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
**Runtime:** 3 ms (beats 17.22%)  
**Memory:** 42.4 MB (beats 51.55%)  
**Submitted:** 2026-12-21T02:57:57.354Z  

```java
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

```

---

[View on LeetCode](https://leetcode.com/problems/permutation-sequence/)