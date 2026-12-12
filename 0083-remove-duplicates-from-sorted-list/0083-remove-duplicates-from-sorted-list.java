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
    public ListNode deleteDuplicates(ListNode head) {
        if(head == null || head.next == null)return head; 
        ListNode temp = head;
    
        int last = head.val;
        while(temp != null && temp.next != null){
            if(temp.next.val == last){
                temp.next = temp.next.next;
            }
            else{
                temp = temp.next;
                last = temp.val;
            }
        }
        return head;
    }
}