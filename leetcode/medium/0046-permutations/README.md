# Permutations

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array `nums` of distinct integers, return all the possible permutations. You can return the answer in  **any order**.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,2,3]
Output: [[1,2,3],[1,3,2],[2,1,3],[2,3,1],[3,1,2],[3,2,1]]

```

 **Example 2:** 

```
Input: nums = [0,1]
Output: [[0,1],[1,0]]

```

 **Example 3:** 

```
Input: nums = [1]
Output: [[1]]

```

 

 **Constraints:** 

- 1 <= nums.length <= 6
- -10 <= nums[i] <= 10
- All the integers of nums are unique.

## Solution

**Language:** Java  
**Runtime:** 0 ms (beats 100.00%)  
**Memory:** 45.1 MB (beats 26.87%)  
**Submitted:** 2026-12-15T03:55:27.006Z  

```java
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

```

---

[View on LeetCode](https://leetcode.com/problems/permutations/)