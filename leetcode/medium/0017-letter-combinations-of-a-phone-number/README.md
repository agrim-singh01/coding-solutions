# Letter Combinations of a Phone Number

![Difficulty](https://img.shields.io/badge/Difficulty-Medium-yellow)

## Problem

Given a string containing digits from `2-9` inclusive, return all possible letter combinations that the number could represent. Return the answer in **any order**.

A mapping of digits to letters (just like on the telephone buttons) is given below. Note that 1 does not map to any letters.

 

Original
Java
 **Example 1:** 

```
Input: digits = "23"
Output: ["ad","ae","af","bd","be","bf","cd","ce","cf"]

```

 **Example 2:** 

```
Input: digits = "2"
Output: ["a","b","c"]

```

 

 **Constraints:** 

- `1 <= digits.length <= 4`
- `digits[i]` is a digit in the range `['2', '9']`.

## Solution

**Language:** Java  
**Runtime:** 3 ms (beats 36.24%)  
**Memory:** 43.2 MB (beats 36.97%)  
**Submitted:** 2026-12-16T03:08:16.555Z  

```java
class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> ans = new ArrayList<>();
        
        // Edge case: return an empty list if input is empty
        if (digits == null || digits.isEmpty()) {
            return ans;
        }

        Map<Character, String> map = new HashMap<>();
        map.put('2', "abc");
        map.put('3', "def");
        map.put('4', "ghi");
        map.put('5', "jkl");
        map.put('6', "mno");
        map.put('7', "pqrs");
        map.put('8', "tuv");
        map.put('9', "wxyz");

        solve(0, digits, "", map, ans);
        return ans;
    }

    private void solve(int index, String s, String temp, Map<Character, String> map, List<String> ans) {
        if (index == s.length()) {
            ans.add(temp);
            return;
        }

        char ch = s.charAt(index);
        String str = map.get(ch);

        for (int i = 0; i < str.length(); i++) {
            temp += str.charAt(i);
            solve(index + 1, s, temp, map, ans);
            temp = temp.substring(0, temp.length() - 1);
        }
    }
}

```

---

[View on LeetCode](https://leetcode.com/problems/letter-combinations-of-a-phone-number/)