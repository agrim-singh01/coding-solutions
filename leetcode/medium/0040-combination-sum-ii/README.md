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
**Runtime:** 6 ms (beats 85.09%)  
**Memory:** 44.3 MB (beats 95.40%)  
**Submitted:** 2026-12-28T11:31:11.963Z  

```java
class Solution {
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        List<List<Integer>> res = new ArrayList<>();
        solve(0,target,candidates,new ArrayList<>(),res);
        return res;
    }
    private void solve(int idx,int target,int[] arr,List<Integer> curr,List<List<Integer>> res){
        //base case;
        if(target == 0){
            res.add(new ArrayList<>(curr));
            return;
        }
       //for-loop
       for(int i = idx;i<arr.length;i++){
        if(arr[i]>target){
            break;
        }
        if(i>idx && arr[i-1]==arr[i]){
            continue;
        }
        curr.add(arr[i]);
        solve(i+1,target-arr[i],arr,curr,res);
        curr.remove(curr.size()-1);
       }
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/combination-sum-ii/)