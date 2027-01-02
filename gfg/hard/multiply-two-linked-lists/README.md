# Multiply Two Linked Lists

![Difficulty](https://img.shields.io/badge/Difficulty-Hard-red)

## Problem

Given the heads of two singly linked lists **L1** and **L2**, where each node stores a single digit of a non-negative integer, return the product of the two numbers represented by the linked lists. Since the answer can be very large, return it modulo 10^9 + 7.

 **Note:** The digits are stored in the same order as the number (most significant digit first).

 **Examples :** 

```
Input: L1 = 3 -> 2, L2 = 2
Output: 64
Explanation: 

Multiplication of 32 and 2 gives 64.

``` ```
Input: L1 = 1 -> 0 -> 0, L2 = 1 -> 0
Output: 1000
Explanation: 

Multiplication of 100 and 10 gives 1000.
```

 **Constraints:** 1 ≤ number of nodes ≤ 10^5 0 ≤ node->data ≤ 9

## Solution

**Language:** Java  
**Runtime:** 0.14 s  
**Memory:** N/A  
**Submitted:** 2027-01-02T04:30:25.326Z  

```java
/* Node Structure
class Node {
    int data;
    Node next;
    Node(int key) {
        data = key;
        next = null;
    }
} 
*/
class Solution {
    static final long MOD = 1000000007L;

    int multiplyTwoLists(Node first, Node second) {
            long num1  = listnumber(first);
            long num2 = listnumber(second);
            long product = (num1 * num2)%MOD;
            return (int)product;
    }
    long listnumber(Node head) {
            long num = 0;
            Node curr = head;
            while (curr != null) {
                num = num * 10 + curr.data;
                curr = curr.next;
            }
            return num;
        }
        
}
```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/multiply-two-linked-lists/1)