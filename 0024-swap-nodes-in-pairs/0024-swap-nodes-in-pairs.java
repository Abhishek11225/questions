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
    public ListNode swapPairs(ListNode head) {
        int k=2;
        ListNode curr=head;
        ListNode dummy=new ListNode(-1);
        ListNode temp=dummy;

        while(curr!=null){
            ListNode gino=curr;
            int count=0;
            ListNode start=curr;

            while(gino!=null&&count<k){
                gino=gino.next;
                count++;
            }
            if(count<k){
                temp.next=curr;
                break;
            }
            else{
                ListNode prev=null;
                for(int i=0;i<k;i++){
                    ListNode forw=curr.next;
                    curr.next=prev;
                    prev=curr;
                    curr=forw;
                }
                temp.next=prev;
                temp=start;
                curr=gino;

            }
        }
        return dummy.next;
    }
}