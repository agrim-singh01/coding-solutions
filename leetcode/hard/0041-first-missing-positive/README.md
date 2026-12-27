# First Missing Positive

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given an unsorted integer array `nums`. Return the *smallest positive integer* that is *not present* in `nums`.

You must implement an algorithm that runs in `O(n)` time and uses `O(1)` auxiliary space.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,2,0]
Output: 3
Explanation: The numbers in the range [1,2] are all in the array.

```

 **Example 2:** 

```
Input: nums = [3,4,-1,1]
Output: 2
Explanation: 1 is in the array but 2 is missing.

```

 **Example 3:** 

```
Input: nums = [7,8,9,11,12]
Output: 1
Explanation: The smallest positive integer 1 is missing.

```

 

 **Constraints:** 

- `1 <= nums.length <= 105`
- `-231 <= nums[i] <= 231 - 1`

## Solution

**Language:** Java  
**Runtime:** 19 ms (beats 21.65%)  
**Memory:** 115.9 MB (beats 9.82%)  
**Submitted:** 2026-12-27T11:20:05.386Z  

```java
class Solution {
    public int firstMissingPositive(int[] nums) {
        if(nums[0]==1 && nums.length == 1){
            return 2;
        }
        Set<Integer> set = new HashSet<>();
        for(int num : nums){
            set.add(num);
        }
       for(int i=1;i<=nums.length;i++){
        if(!set.contains(i)){
            return i;
        }
       }
       return nums.length + 1;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/first-missing-positive/)