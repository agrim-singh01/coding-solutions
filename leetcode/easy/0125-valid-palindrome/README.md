# Valid Palindrome

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

A phrase is a **palindrome** if, after converting all uppercase letters into lowercase letters and removing all non-alphanumeric characters, it reads the same forward and backward. Alphanumeric characters include letters and numbers.

Given a string `s`, return `true` *if it is a **palindrome**, or* `false` *otherwise*.

 

Original
Java
 **Example 1:** 

```
Input: s = "A man, a plan, a canal: Panama"
Output: true
Explanation: "amanaplanacanalpanama" is a palindrome.

```

 **Example 2:** 

```
Input: s = "race a car"
Output: false
Explanation: "raceacar" is not a palindrome.

```

 **Example 3:** 

```
Input: s = " "
Output: true
Explanation: s is an empty string "" after removing non-alphanumeric characters.
Since an empty string reads the same forward and backward, it is a palindrome.

```

 

 **Constraints:** 

- `1 <= s.length <= 2 * 105`
- `s` consists only of printable ASCII characters.

## Solution

**Language:** Java  
**Runtime:** 15 ms (beats 23.99%)  
**Memory:** 58.6 MB (beats 5.32%)  
**Submitted:** 2026-12-18T17:39:08.584Z  

```java
class Solution {
    public boolean isPalindrome(String s) {
       return palindrome(s,0,s.length()-1);
    }
    private boolean palindrome(String s,int left,int right){
        if(left>=right){
            return true;
        }
        char i = s.charAt(left);
        char j = s.charAt(right);

        if(Character.isLetterOrDigit(i)== false){
            return palindrome(s,left+1,right);
        }
        if(Character.isLetterOrDigit(j)==false){
          return  palindrome(s,left,right-1);
        }
        if(Character.toLowerCase(i) != Character.toLowerCase(j)){
            return false;
        }
        return palindrome(s,left+1,right-1);
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/valid-palindrome/)