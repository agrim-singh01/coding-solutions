# Combination Sum II

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a collection of candidate numbers (`candidates`) and a target number (`target`), find all unique combinations in `candidates` where the candidate numbers sum to `target`.

Each number in `candidates` may only be used **once** in the combination.

 **Note:**  The solution set must not contain duplicate combinations.

 

Original
Java
 **Example 1:** 

```
Input: candidates = [10,1,2,7,6,1,5], target = 8
Output: 
[
[1,1,6],
[1,2,5],
[1,7],
[2,6]
]

```

 **Example 2:** 

```
Input: candidates = [2,5,2,1,2], target = 5
Output: 
[
[1,2,2],
[5]
]

```

 

 **Constraints:** 

- `1 <= candidates.length <= 100`
- `1 <= candidates[i] <= 50`
- `1 <= target <= 30`

## Solution

**Language:** Java  
**Runtime:** 2 ms  
**Memory:** 41.9 MB  
**Submitted:** 2026-12-27T17:35:32.440Z  

```java
class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidiates);
        Set<List<Integer>> res = new HashSet<>();
        solve(0,0,candidates,target,new ArrayList<>(),res);
        return new ArrayList<>(res);
    }
    private void solve(int i,int sum,int[] arr,int target,List<Integer> curr,Set<List<Integer>> res){
        //base case
        if(i==arr.length){
            if(target == 0){
                res.add(new ArrayList<>(curr));
            }
            return;
        }
        if(arr[i]<=target){
            curr.add(arr[i]);
            solve(i+1,sum,arr,target-arr[i],curr,res);
            //backtrack
            curr.remove(curr.size()-1);
        }
        solve(i+1,sum,arr,target,curr,res);

    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/combination-sum-ii/)