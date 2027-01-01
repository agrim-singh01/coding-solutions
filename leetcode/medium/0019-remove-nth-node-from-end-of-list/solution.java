/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public int length(ListNode temp){
        int count = 0;
        while(temp!=null){
            count++;
            temp=temp.next;
        }
        return count;
    }
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int len = length(head);
         if (len == n) {
            return head.next;
        }
        ListNode temp = head;
      int  k=len-n-1;
        for(int i=0;i<k;i++){
            temp=temp.next;
        }
        temp.next=temp.next.next;
        return head;
    }
}