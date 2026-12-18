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
    public void reorderList(ListNode head) {
        ListNode slow=head;
        ListNode fast=head;
      

        while(fast!=null&&fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        
        ListNode curr=slow.next;
        slow.next=null;
        
       
        ListNode prev=null;

        while(curr!=null){
            ListNode forw=curr.next;

            curr.next=prev;
            prev=curr;
            curr=forw;
        }
        ListNode a=head;
        ListNode b=prev;
        ListNode dummy=new ListNode(-1);
        ListNode temp=dummy;

        while(b!=null&&a!=null){
            temp.next=a;
            temp=temp.next;
            a=a.next;
            


            temp.next=b;
            temp=temp.next;
            b=b.next;

            
        }
        if(a!=null&&b==null){
            temp.next=a;

        }
        else{
            temp.next=b;
        }
        return ;


        
    }
}