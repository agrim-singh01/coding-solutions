# Rearrange Array Elements by Sign

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

You are given a  **0-indexed**  integer array `nums` of  **even**  length consisting of an  **equal**  number of positive and negative integers.

You should return the array of nums such that the array follows the given conditions:

- Every consecutive pair of integers have opposite signs.
- For all integers with the same sign, the order in which they were present in nums is preserved.
- The rearranged array begins with a positive integer.

Return  *the modified array after rearranging the elements to satisfy the aforementioned conditions*.

 

Original
Java
 **Example 1:** 

```
Input: nums = [3,1,-2,-5,2,-4]
Output: [3,-2,1,-5,2,-4]
Explanation:
The positive integers in nums are [3,1,2]. The negative integers are [-2,-5,-4].
The only possible way to rearrange them such that they satisfy all conditions is [3,-2,1,-5,2,-4].
Other ways such as [1,-2,2,-5,3,-4], [3,1,2,-2,-5,-4], [-2,3,-5,1,-4,2] are incorrect because they do not satisfy one or more conditions.  

```

 **Example 2:** 

```
Input: nums = [-1,1]
Output: [1,-1]
Explanation:
1 is the only positive integer and -1 the only negative integer in nums.
So nums is rearranged to [1,-1].

```

 

 **Constraints:** 

- 2 <= nums.length <= 2 * 105
- nums.length is even
- 1 <= |nums[i]| <= 105
- nums consists of equal number of positive and negative integers.

 

It is not required to do the modifications in-place.

## Solution

**Language:** Java  
**Runtime:** 10 ms (beats 8.44%)  
**Memory:** 172.3 MB (beats 90.50%)  
**Submitted:** 2026-12-08T07:24:20.878Z  

```java
class Solution {
    public int[] rearrangeArray(int[] nums) {
        ArrayList<Integer> list1 = new ArrayList<>();
        ArrayList<Integer> list2 = new ArrayList<>();
        for(int i=0;i<nums.length;i++){
            if(nums[i] > 0){
                list1.add(nums[i]);
            }else{
                list2.add(nums[i]);
            }
        }
            int[] result = new int[nums.length];
            for(int i=0;i<list1.size();i++){
                result[i*2]=list1.get(i);
                result[i*2+1]=list2.get(i);
            }
           
            return result;

    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/rearrange-array-elements-by-sign/)