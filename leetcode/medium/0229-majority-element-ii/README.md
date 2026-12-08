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
**Runtime:** 2 ms (beats 99.91%)  
**Memory:** 51.8 MB (beats 74.42%)  
**Submitted:** 2026-12-08T18:47:35.347Z  

```java
class Solution {
    public List<Integer> majorityElement(int[] nums) {
        ArrayList<Integer> list = new ArrayList<>();
        int c1=0,c2=0,co1=0,co2=0;
        for(int num : nums){
            if(num == c1){
                co1++;
            }else if(num == c2){
                co2++;
            }else if(co1 == 0){
                c1=num;
                co1=1;
            }else if(co2 == 0){
                c2 = num;
                co2 = 1;
            }else{
                co1--;
                co2--;
            }
        }
        co1=0;co2=0;
        for(int num : nums){
           
            if(c1 == num){
                co1++;
            }
             if(c2 == num){
                co2++;
            }
           
        }
         if(co1>nums.length/3){
                list.add(c1);
            }
             if(co2>nums.length/3 && c1 != c2){
                list.add(c2);
            }
        return list;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/majority-element-ii/)