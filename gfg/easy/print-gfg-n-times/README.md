# Print GFG n times

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given a positive number **n**, print the string "GFG" exactly n times separated by a single space.

 **Examples:** 

```
Input: n = 5
Output: GFG GFG GFG GFG GFG
Explanation: The string "GFG" is printed 5 times, with each instance separated by a space.
``` ```
Input: 3
Output: GFG GFG GFG
Explanation: The string "GFG" is printed 3 times separated by spaces.
```

## Solution

**Language:** Java  
**Runtime:** 0.16 s  
**Memory:** N/A  
**Submitted:** 2026-12-18T12:03:43.525Z  

```java
class Solution {
    void printGfg(int n) {
        print(1,n);
    }
    private void print(int i,int n){
        if(i>n){
            return;
        }
        System.out.print("GFG"+" ");
        print(i+1,n);
    }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/print-gfg-n-times/1)