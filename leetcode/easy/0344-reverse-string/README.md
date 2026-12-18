# Reverse String

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Write a function that reverses a string. The input string is given as an array of characters `s`.

You must do this by modifying the input array in-place with `O(1)` extra memory.

 

Original
Java
 **Example 1:** 

```
Input: s = ["h","e","l","l","o"]
Output: ["o","l","l","e","h"]

```

 **Example 2:** 

```
Input: s = ["H","a","n","n","a","h"]
Output: ["h","a","n","n","a","H"]

```

 

 **Constraints:** 

- `1 <= s.length <= 105`
- `s[i]` is a printable ascii character.

## Solution

**Language:** Java  
**Runtime:** 2 ms (beats 11.25%)  
**Memory:** 48.9 MB (beats 7.51%)  
**Submitted:** 2026-12-18T15:45:32.557Z  

```java
class Solution {
    public void reverseString(char[] s) {
        reverse(s,0,s.length-1);
    }
    private void reverse(char[] s,int left,int right){
        if(left>=right){
            return;
        }
        char temp=s[left];
        s[left]=s[right];
        s[right]=temp;
        reverse(s,left+1,right-1);
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/reverse-string/)