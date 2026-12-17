# Check if the Sentence Is Pangram

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

A **pangram** is a sentence where every letter of the English alphabet appears at least once.

Given a string `sentence` containing only lowercase English letters, return `true` *if* `sentence` *is a **pangram**, or* `false` *otherwise.* 

 

Original
Java
 **Example 1:** 

```
Input: sentence = "thequickbrownfoxjumpsoverthelazydog"
Output: true
Explanation: sentence contains at least one of every letter of the English alphabet.

```

 **Example 2:** 

```
Input: sentence = "leetcode"
Output: false

```

 

 **Constraints:** 

- `1 <= sentence.length <= 1000`
- `sentence` consists of lowercase English letters.

## Solution

**Language:** Java  
**Runtime:** 3 ms (beats 39.52%)  
**Memory:** 42.7 MB (beats 9.35%)  
**Submitted:** 2026-12-17T03:36:23.352Z  

```java
class Solution {
    public boolean checkIfPangram(String sentence) {
        if(sentence.length()<26){
            return false;
        }
        Set<Character> set = new HashSet<>();
        for(char num : sentence.toCharArray()){
            set.add(num);
        }
        if(set.size()==26){
            return true;
        }
        return false;
    }
}
```

---

[View on LeetCode](https://leetcode.com/problems/check-if-the-sentence-is-pangram/)