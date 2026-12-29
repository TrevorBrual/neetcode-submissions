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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy = new ListNode(0);
        ListNode node = dummy;

        while(list1 != null && list2 != null){
            if(list1.val < list2.val){ // Head of list1 is smaller
                node.next = list1; // attach list1's node to merged list
                list1 = list1.next; // Move the list1 pointer to the next node
            } else { 
                node.next = list2; // Head of list 2 is smaller, so attach list2's node to merged list 
                list2 = list2.next; // Moved the list2 pointer to the next node
            }
            node = node.next; // Move node pointer to next position in merged list
        }
        // This attached the remaining nodes to the megred
        if(list1 != null){
            node.next = list1;
        } else {
            node.next = list2;
        }   
        return dummy.next;
    }
}