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