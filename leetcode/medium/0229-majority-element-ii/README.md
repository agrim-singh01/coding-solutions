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
**Runtime:** 16 ms (beats 21.06%)  
**Memory:** 52.6 MB (beats 20.46%)  
**Submitted:** 2026-12-08T18:07:39.123Z  

```java
class Solution {
    public List<Integer> majorityElement(int[] nums) {
        int comp = nums.length/3;
        HashMap<Integer,Integer> map = new HashMap<>();
        ArrayList<Integer> list = new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            if(list.contains(nums[i])){
                continue;
            }
            int count = map.getOrDefault(nums[i],0)+1;
            map.put(nums[i],count);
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