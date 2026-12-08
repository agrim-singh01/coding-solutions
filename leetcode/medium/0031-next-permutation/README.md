# Next Permutation

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

A  **permutation**  of an array of integers is an arrangement of its members into a sequence or linear order.

- For example, for arr = [1, 2, 3], the following are all the permutations of arr: [1, 2, 3], [1, 3, 2], [2, 1, 3], [2, 3, 1], [3, 1, 2], [3, 2, 1].

The  **next permutation**  of an array of integers is the next lexicographically greater permutation of its integer. More formally, if all the permutations of the array are sorted in one container according to their lexicographical order, then the  **next permutation**  of that array is the permutation that follows it in the sorted container. If such arrangement is not possible, the array must be rearranged as the lowest possible order (i.e., sorted in ascending order).

Examples:

- The next permutation of arr = [1, 2, 3] is [1, 3, 2].
- The next permutation of arr = [2, 3, 1] is [3, 1, 2].
- The next permutation of arr = [3, 2, 1] is [1, 2, 3] because [3, 2, 1] does not have a lexicographical larger rearrangement.

Given an array of integers `nums`,  *find the next permutation of*  `nums`.

The replacement must be  **in place**  and use only constant extra memory.

 

Original
Java
 **Example 1:** 

```
Input: nums = [1,2,3]
Output: [1,3,2]

```

 **Example 2:** 

```
Input: nums = [3,2,1]
Output: [1,2,3]

```

 **Example 3:** 

```
Input: nums = [1,1,5]
Output: [1,5,1]

```

 

 **Constraints:** 

- 1 <= nums.length <= 100
- 0 <= nums[i] <= 100

## Solution

**Language:** Java  
**Runtime:** 0 ms  
**Memory:** 42.4 MB  
**Submitted:** 2026-12-08T12:58:50.238Z  

```java
class Solution {
    public void nextPermutation(int[] nums) {
      int pivot = 0,sum=0,left=0;
      for(int num : nums){
        sum+=num;
      }
      for(int i=0;i<nums.length;i++){
        int right=0;
        right=sum-left-nums[i];
        if(left==right){
            pivot=i;
        }
        left+=nums[i];
        for(int j=nums.length-1;j>pivot;j--){
            if(nums[pivot]<nums[j]){
                swap(nums,pivot,j);
                break;
            }int lefts=j+1;
        int rights=nums.length-1;
        reverse(nums,lefts,rights);
        }
        

      }
        
    }
    private void swap(int[] nums,int pivot,int sec){
        int temp = nums[pivot];
        nums[pivot]=nums[sec];
        nums[sec]=temp;
    }
    private void reverse(int[] nums,int left,int right){
        while(left<right){
            int temp=nums[left];
            nums[left]=nums[right];
            nums[right]=temp;
            left++;
            right--;
        }
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/next-permutation/)