# Finding 3-Digit Even Numbers

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

You are given an integer array `digits`, where each element is a digit. The array may contain duplicates.

You need to find **all** the **unique** integers that follow the given requirements:

- The integer consists of the **concatenation** of **three** elements from `digits` in **any** arbitrary order.
- The integer does not have **leading zeros**.
- The integer is **even**.

For example, if the given `digits` were `[1, 2, 3]`, integers `132` and `312` follow the requirements.

Return *a **sorted** array of the unique integers.* 

 

Original
Java
 **Example 1:** 

```
Input: digits = [2,1,3,0]
Output: [102,120,130,132,210,230,302,310,312,320]
Explanation: All the possible integers that follow the requirements are in the output array. 
Notice that there are no odd integers or integers with leading zeros.

```

 **Example 2:** 

```
Input: digits = [2,2,8,8,2]
Output: [222,228,282,288,822,828,882]
Explanation: The same digit can be used as many times as it appears in digits. 
In this example, the digit 8 is used twice each time in 288, 828, and 882. 

```

 **Example 3:** 

```
Input: digits = [3,7,5]
Output: []
Explanation: No even integers can be formed using the given digits.

```

 

 **Constraints:** 

- `3 <= digits.length <= 100`
- `0 <= digits[i] <= 9`

## Solution

**Language:** Java  
**Runtime:** 68 ms (beats 57.31%)  
**Memory:** 44.8 MB (beats 98.78%)  
**Submitted:** 2026-12-17T04:53:46.845Z  

```java
class Solution {
    public int[] findEvenNumbers(int[] digits) {
        boolean[] tf = new boolean[900];
        int count = 0;

        for (int i = 0; i < digits.length; i++) {
            if (digits[i] == 0) {
                continue;
            }
            for (int j = 0; j < digits.length; j++) {
                if (i == j) {
                    continue;
                }
                for (int k = 0; k < digits.length; k++) {
                    if (i == k || j == k || digits[k] % 2 != 0) {
                        continue;
                    }
                    
                    int num = digits[i] * 100 + digits[j] * 10 + digits[k];
                    if (!tf[num - 100]) {
                        tf[num - 100] = true;
                        count++;
                    }
                }
            }
        }

        int[] result = new int[count];
        int idx = 0;
        for (int i = 0; i < 900; i++) {
            if (tf[i]) {
                result[idx++] = i + 100;
            }
        }

        return result;
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/finding-3-digit-even-numbers/)