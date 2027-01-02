# Subtraction in Linked List

![Difficulty](https://img.shields.io/badge/Difficulty-Easy-green)

## Problem

Given two linked lists representing two large positive numbers, subtract the smaller number from the larger one and return the head of the linked list representing the result.

The returned linked list must not contain any leading zeros, except when the resulting number is zero itself (which should be represented as a single node with value 0).

 **Examples:** 

```
Input: head1: 1->0->0, head2: 1->2
Output: 8->8
Explanation: First linked list represents 100 and the second one represents 12. 12 subtracted from 100 gives us 88 as the result. It is represented as 8->8 in the linked list.

``` ```
Input: head1: 6->3, head2: 7->1->0
Output: 6->4->7
Explanation: First linked list represents 63 and the second one represents 710. 63 subtracted from 710 gives us 647 as the result. It is represented as 6->4->7 in the linked list.
```

## Solution

**Language:** Java  
**Runtime:** 1.48 s  
**Memory:** N/A  
**Submitted:** 2027-01-02T04:03:28.765Z  

```java
class Solution {
    public int check(Node head1, Node head2) {
        int l1 = length(head1);
        int l2 = length(head2);
        if (l1 > l2) {
            return 1;
        }
        if (l2 > l1) {
            return -1;
        }
        Node h1 = head1;
        Node h2 = head2;
        while (h1 != null && h2 != null) {
            if (h1.data > h2.data) {
                return 1;
            }
            if (h2.data > h1.data) {
                return -1;
            }
            h1 = h1.next;
            h2 = h2.next;
        }
        return 0;
    }

    public Node subLinkedList(Node head1, Node head2) {
        Node h1 = removeLeadingZeros(head1);
        Node h2 = removeLeadingZeros(head2);
        if (check(h1, h2) < 0) {
            Node temp = h1;
            h1 = h2;
            h2 = temp;
        }
        h1 = reverseList(h1);
        h2 = reverseList(h2);

        Node dummy = new Node(-1);
        Node temp = dummy;
        int borrow = 0;

        while (h1 != null) {
            int a = h1.data - borrow;
            int b = (h2 == null) ? 0 : h2.data;

            if (a < b) {
                a += 10;
                borrow = 1;
            } else {
                borrow = 0;
            }

            temp.next = new Node(a - b);
            temp = temp.next;
            h1 = h1.next;
            if (h2 != null) {
                h2 = h2.next;
            }
        }

        Node ans = reverseList(dummy.next);
        return removeLeadingZeros(ans);
    }

    public Node removeLeadingZeros(Node temp) {
        while (temp != null && temp.data == 0 && temp.next != null) {
            temp = temp.next;
        }
        return temp;
    }

    private int length(Node head) {
        int count = 0;
        Node curr = head;
        while (curr != null) {
            count++;
            curr = curr.next;
        }
        return count;
    }

    public Node reverseList(Node head) {
        Node prev = null;
        Node curr = head;
        while (curr != null) {
            Node next = curr.next;
            curr.next = prev;
            prev = curr;
            curr = next;
        }
        return prev;
    }
}

```

---

[View on GeeksforGeeks](https://practice.geeksforgeeks.org/problems/subtraction-in-linked-list/1)