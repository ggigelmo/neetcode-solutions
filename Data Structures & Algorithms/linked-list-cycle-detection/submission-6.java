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
            index = -1;
            return false;
        }
        else if (head.next == null){
            index = -1;
            return false;
        }
        ListNode current = head.next;
        ListNode save = head; //second pointer
        while (current.next != null){
            if (current.next.val == save.val){
                    return true;
                }
            while (save.val != current.val){
                if (current.next.val == save.val){
                    return true;
                }
                save = save.next;
                index++;
            }

            current = current.next;
            save = head;
        }
        index = -1;
        return false;
    }
}
