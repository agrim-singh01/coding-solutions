# Subsets II

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer array `nums` that may contain duplicates, return *all possible* *subsets** (the power set)*.

The solution set **must not** contain duplicate subsets. Return the solution in **any order**.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,2,2]
Output: [[],[1],[1,2],[1,2,2],[2],[2,2]]

```

 **Example 2:** 

```
Input: nums = [0]
Output: [[],[0]]

```

 

 **Constraints:** 

- `1 <= nums.length <= 10`
- `-10 <= nums[i] <= 10`

## Solution

**Language:** Java  
**Runtime:** 3 ms (beats 79.77%)  
**Memory:** 44.2 MB (beats 96.46%)  
**Submitted:** 2026-12-25T14:12:08.896Z  

```java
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
    

```

---

[View on LeetCode](https://leetcode.com/problems/subsets-ii/)