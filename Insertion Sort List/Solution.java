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
    public ListNode insertionSortList(ListNode head) {
        ListNode curr = head.next;
        ListNode prev = head;
        while(curr!=null){
            ListNode temp = insert(head,prev,curr);
            if(temp!=null){
                curr = prev.next;
                head = temp;
            }else{
                prev = curr;
                curr = curr.next;
            }
        }
        return head;

    }

    private ListNode insert(ListNode head, ListNode previous, ListNode curr){
        ListNode temp = head;
        ListNode prev = null;
        while(temp!=null && temp.val <= curr.val){
            prev = temp;
            temp = temp.next;
            if(temp == curr) return null;
        }
        previous.next = curr.next;
        curr.next = temp;
        if(prev != null){
            prev.next = curr;
            return null;
        }else{
            return curr;
        }


    }
}