# Valid Anagram

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two strings `s` and `t`, return `true` if `t` is an anagram of `s`, and `false` otherwise.

 

Original
Java
 **Example 1:** 

 **Input:**  s = "anagram", t = "nagaram"

 **Output:**  true

 **Example 2:** 

 **Input:**  s = "rat", t = "car"

 **Output:**  false

 

 **Constraints:** 

- 1 <= s.length, t.length <= 5 * 104
- s and t consist of lowercase English letters.

 

 **Follow up:**  What if the inputs contain Unicode characters? How would you adapt your solution to such a case?

## Solution

**Language:** Java  
**Runtime:** 16 ms (beats 25.45%)  
**Memory:** 46.1 MB (beats 31.67%)  
**Submitted:** 2026-12-02T18:18:15.226Z  

```java
class Solution {
    public boolean isAnagram(String s, String t) {
       if(s.length() != t.length()){
        return false;
       }
       HashMap<Character,Integer> map1 = new HashMap<>();
       HashMap<Character,Integer> map2 = new HashMap<>();
       for(int i=0;i<s.length();i++){
        char ss = s.charAt(i);
        map1.put(ss,map1.getOrDefault(ss,0)+1);
       }
       for(int i=0;i<t.length();i++){
        char tt = t.charAt(i);
        map2.put(tt,map2.getOrDefault(tt,0)+1);
       }
       return map1.equals(map2); 
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/valid-anagram/)