class Solution {
    public ListNode mergeInBetween(ListNode list1, int a, int b, ListNode list2) {

        ListNode curr = list1;
        ListNode temp = list1;

        for(int i = 0; i < a-1; i++) {
            curr = curr.next;
        }

        for(int i = 0; i < b; i++) {
            temp = temp.next;
        }

        ListNode op = temp.next;

        curr.next = list2;

        ListNode aage = list2;

        while(aage.next != null) {
            aage = aage.next;
        }

        aage.next = op;

        return list1;
    }
}