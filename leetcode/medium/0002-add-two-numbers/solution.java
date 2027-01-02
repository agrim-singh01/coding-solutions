class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        int len1 = length(l1);
        int len2 = length(l2);
        
        if (len1 < len2) {
            ListNode temp = l1;
            l1 = l2;
            l2 = temp;
        }
        
        ListNode dummy = new ListNode(-1);
        ListNode temp = dummy;
        int carry = 0;
        
        while (l1 != null) {
            int sum = (l2 == null) ? 0 : l2.val;
            sum += l1.val + carry;
            
            carry = sum / 10;
            temp.next = new ListNode(sum % 10);
            temp = temp.next;
            
            l1 = l1.next;
            l2 = (l2 == null) ? null : l2.next;
        }
        
        if (carry > 0) {
            temp.next = new ListNode(carry);
            temp = temp.next;
        }
        
        return dummy.next;
    }

  
    private int length(ListNode head) {
        int count = 0;
        while (head != null) {
            count++;
            head = head.next;
        }
        return count;
    }
}
