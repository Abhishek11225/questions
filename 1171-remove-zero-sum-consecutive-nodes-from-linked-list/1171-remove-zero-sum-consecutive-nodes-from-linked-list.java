class Solution {
    public ListNode removeZeroSumSublists(ListNode head) {

        if(head == null) return head;
        if(head!=null&&head.next!=null&&head.val+head.next.val==0&&head.next.next==null){
return head.next.next;
        }

        ListNode dummy = new ListNode(0);
        dummy.next = head;

        ListNode curr = dummy;

        while(curr != null) {
            int sum = 0;
            ListNode temp = curr.next;

            while(temp != null) {
                sum += temp.val;

                if(sum == 0) {
                    curr.next = temp.next;
                    temp = curr.next;
                } else {
                    temp = temp.next;
                }
            }

            curr = curr.next;
        }

        return dummy.next;
    }
}