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
        ListNode start = head, i = head.next;
        while(i != null) {
            head = start;
            int key = i.val;
            int temp;
            while(head != i && key >= head.val)
                head = head.next;
            
            while(head != i) {
                temp = head.val;
                head.val = key;
                key = temp;
                head = head.next;
            }
            head.val = key;
            i = i.next;
        }
        return start;
    }
}