# Print n to 1 Without Loop

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given an integer **n**, print all numbers from n to 1 in decreasing order, separated by spaces, without using any loops.

 **Examples :** 

```
Input: n = 5
Output: 5 4 3 2 1
Explanation: The numbers from 5 to 1 are printed in decreasing order.
``` ```
Input: n = 3
Output: 3 2 1
Explanation: The numbers from 3 to 1 are printed in decreasing order
```

## Solution

**Language:** Java  
**Runtime:** 0.19 s  
**Memory:** N/A  
**Submitted:** 2026-12-18T12:42:37.349Z  

```java
class Solution {
    public void printNos(int n) {
        if(n==0) return;
        System.out.print(n+" ");
      printNos(n-1);
    }
    // private void print(int i,int n){
    //     if(i==0){
    //         return;
    //     }
    //     System.out.print(i+" ");
    //     print(i-1,n);
    // }
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/print-n-to-1-without-loop/1)