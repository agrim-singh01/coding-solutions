# Remove All Adjacent Duplicates In String

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given a string `s` consisting of lowercase English letters. A **duplicate removal** consists of choosing two **adjacent** and **equal** letters and removing them.

We repeatedly make **duplicate removals** on `s` until we no longer can.

Return *the final string after all such duplicate removals have been made*. It can be proven that the answer is **unique**.

 

Original
Java
 **Example 1:** 

```
Input: s = "abbaca"
Output: "ca"
Explanation: 
For example, in "abbaca" we could remove "bb" since the letters are adjacent and equal, and this is the only possible move. The result of this move is that the string is "aaca", of which only "aa" is possible, so the final string is "ca".

```

 **Example 2:** 

```
Input: s = "azxxzy"
Output: "ay"

```

 

 **Constraints:** 

- `1 <= s.length <= 105`
- `s` consists of lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 316 ms (beats 5.02%)  
**Memory:** 94.3 MB (beats 6.77%)  
**Submitted:** 2026-12-16T04:24:09.684Z  

```java
class Solution {
    public String removeDuplicates(String s) {
        return solve(s, "", 0);
    }

    private String solve(String s, String temp, int i) {
        if (i == s.length()) {
            return temp;
        }
        
        if (temp.length() == 0) {
            temp += s.charAt(i);
        } else if (s.charAt(i) == temp.charAt(temp.length() - 1)) {
            temp = temp.substring(0, temp.length() - 1);
        } else {
            temp += s.charAt(i);
        }
        
        return solve(s, temp, i + 1);
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/remove-all-adjacent-duplicates-in-string/)