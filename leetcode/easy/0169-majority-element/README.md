# Majority Element

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an array `nums` of size `n`, return  *the majority element*.

The majority element is the element that appears more than `⌊n / 2⌋` times. You may assume that the majority element always exists in the array.

 

Original
Java
 **Example 1:** 

```
Input: nums = [3,2,3]
Output: 3

```

 **Example 2:** 

```
Input: nums = [2,2,1,1,1,2,2]
Output: 2

```

 

 **Constraints:** 

- n == nums.length
- 1 <= n <= 5 * 104
- -109 <= nums[i] <= 109
- The input is generated such that a majority element will exist in the array.

 

 **Follow-up:**  Could you solve the problem in linear time and in `O(1)` space?

## Solution

**Language:** Java  
**Runtime:** 28 ms (beats 5.35%)  
**Memory:** 55.2 MB (beats 82.43%)  
**Submitted:** 2026-12-08T06:18:44.153Z  

```java
class Solution {
    public int majorityElement(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int comp = nums.length/2;
        for(int num : nums){
            if(map.containsKey(num)){
                map.put(num,map.getOrDefault(num,0)+1);
            }else {
                map.put(num, 1);
            }
            if(map.get(num) > comp){
            return num;
        }
        }
        return -1;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/majority-element/)