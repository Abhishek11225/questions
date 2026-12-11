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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        l1=rev(l1);
        l2=rev(l2);
        int carry=0;
        ListNode dummy=new ListNode(-1);
        ListNode temp=dummy;
        ListNode op=dummy.next;

        while(l1!=null||l2!=null||carry>0){
            int sum=carry;
            if(l1!=null&&l2!=null){
                sum+=l1.val+l2.val;
            }
            else if(l1!=null&&l2==null){
                sum+=l1.val;
            }
            else{
                if(l1==null&&l2!=null){
                    sum+=l2.val;
                }
            }
            int digit=sum%10;
            temp.next=new ListNode(digit);
            temp=temp.next;
            carry=sum/10;
            if(l1!=null){
l1=l1.next;
            }
            if(l2!=null){
l2=l2.next;
            }

        }
        op=rev(dummy.next);
       
        return op;
        
    }
static ListNode rev(ListNode head) {

    ListNode curr = head;
    ListNode prev = null;

    while(curr != null) {

        ListNode forw = curr.next;

        curr.next = prev;
        prev = curr;
        curr = forw;
    }

    return prev;
}


}