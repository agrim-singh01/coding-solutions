# Combination Sum

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an array of **distinct** integers `candidates` and a target integer `target`, return *a list of all **unique combinations** of* `candidates` *where the chosen numbers sum to* `target` *.* You may return the combinations in **any order**.

The **same** number may be chosen from `candidates` an **unlimited number of times**. Two combinations are unique if the frequency of at least one of the chosen numbers is different.

The test cases are generated such that the number of unique combinations that sum up to `target` is less than `150` combinations for the given input.

 

Original
Java
 **Example 1:** 

```
Input: candidates = [2,3,6,7], target = 7
Output: [[2,2,3],[7]]
Explanation:
2 and 3 are candidates, and 2 + 2 + 3 = 7. Note that 2 can be used multiple times.
7 is a candidate, and 7 = 7.
These are the only two combinations.

```

 **Example 2:** 

```
Input: candidates = [2,3,5], target = 8
Output: [[2,2,2,2],[2,3,3],[3,5]]

```

 **Example 3:** 

```
Input: candidates = [2], target = 1
Output: []

```

 

 **Constraints:** 

- `1 <= candidates.length <= 30`
- `2 <= candidates[i] <= 40`
- All elements of `candidates` are **distinct**.
- `1 <= target <= 40`

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 98.67%)  
**Memory:** 45.1 MB (beats 64.81%)  
**Submitted:** 2026-12-27T17:27:52.632Z  

```java
class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
        List<List<Integer>> res = new ArrayList<>();
        solve(0,0,candidates,target,new ArrayList<>(),res);
        return res;
    }
    private void solve(int i,int sum,int[] arr,int target,List<Integer> curr,List<List<Integer>> res){
        //base case
        if(i==arr.length){
            if(target == 0){
                res.add(new ArrayList<>(curr));
            }
            return;
        }
        if(arr[i]<=target){
            curr.add(arr[i]);
            solve(i,sum,arr,target-arr[i],curr,res);
            //backtrack
            curr.remove(curr.size()-1);
        }
        solve(i+1,sum,arr,target,curr,res);

    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/combination-sum/)