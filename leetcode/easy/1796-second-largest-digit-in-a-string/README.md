# Second Largest Digit in a String

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an alphanumeric string `s`, return *the **second largest** numerical digit that appears in* `s` *, or* `-1` *if it does not exist*.

An **alphanumeric** string is a string consisting of lowercase English letters and digits.

 

Original
Java
 **Example 1:** 

```
Input: s = "dfa12321afd"
Output: 2
Explanation: The digits that appear in s are [1, 2, 3]. The second largest digit is 2.

```

 **Example 2:** 

```
Input: s = "abc1111"
Output: -1
Explanation: The digits that appear in s are [1]. There is no second largest digit. 

```

 

 **Constraints:** 

- `1 <= s.length <= 500`
- `s` consists of only lowercase English letters and digits.

## Solution

**Language:** Java  
**Runtime:** 1 ms (beats 100.00%)  
**Memory:** 43 MB (beats 32.79%)  
**Submitted:** 2027-01-02T03:05:22.727Z  

```java
class Solution {
    public int secondHighest(String s) {
        char[] arr = s.toCharArray();
        int largest = Integer.MIN_VALUE;
        int second = Integer.MIN_VALUE;
        
        for(int i=0;i<arr.length;i++){
            if(arr[i]<='9' && arr[i]>='0'){
                int num = arr[i]-'0';
            if(num > largest){
                second = largest;
                largest = num;
            }else if(num > second && num < largest){
                second = num;
            }
            
            }
        }
       
      
        if(second == Integer.MIN_VALUE){
            return -1;
        }
         return second;
        
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/second-largest-digit-in-a-string/)