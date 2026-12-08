# Majority Element II

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given an integer array of size `n`, find all elements that appear more than `⌊n / 3⌋` times.

 

Original
Java
 **Example 1:** 

```
Input: nums = [3,2,3]
Output: [3]

```

 **Example 2:** 

```
Input: nums = [1]
Output: [1]

```

 **Example 3:** 

```
Input: nums = [1,2]
Output: [1,2]

```

 

 **Constraints:** 

- 1 <= nums.length <= 5 * 104
- -109 <= nums[i] <= 109

 

 **Follow up:**  Could you solve the problem in linear time and in `O(1)` space?

## Solution

**Language:** Java  
**Runtime:** 481 ms (beats 5.01%)  
**Memory:** 52 MB (beats 66.70%)  
**Submitted:** 2026-12-08T17:47:54.426Z  

```java
class Solution {
    public List<Integer> majorityElement(int[] nums) {
        ArrayList<Integer> list = new ArrayList<>();
        
        int comp = nums.length/3;
       
        
        for(int i=0;i<nums.length;i++){
            int count = 0;
            if(list.contains(nums[i])){
               continue;
            }
            for(int j=i;j<nums.length;j++){
                if(nums[i]==nums[j]){
                    count++;
                }
            }
            if(count>comp){
                list.add(nums[i]);
            }
        }
        
        return list;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/majority-element-ii/)