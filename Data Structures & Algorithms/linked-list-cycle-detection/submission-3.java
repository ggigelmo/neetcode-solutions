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
    int index = 0;
    public boolean hasCycle(ListNode head) {
        //two pointer solution
        if (head == null){
            return false;
        }
        else if (head.next == null){
            return false;
        }
        ListNode current = head.next;
        ListNode save = head; //second pointer
        while (current.next != null){
            while (save.next.val != current.val){
                if (current.next.val == save.val){
                    return true;
                }
                save = save.next;
                index++;
            }

            current = current.next;
            save = head;
        }
        return false;
    }
}
