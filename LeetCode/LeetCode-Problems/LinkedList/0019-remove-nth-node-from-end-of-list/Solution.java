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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int count=0;
        ListNode curr=head;
        while(curr!=null){
            count++;
            curr=curr.next;
        } curr=head;
        if(count==n){
            return head.next;
        }
         while(curr!=null){
            count--;
            if(count==n){
                curr.next=curr.next.next;
            }
            curr=curr.next;
        }return head;
        
    }
}