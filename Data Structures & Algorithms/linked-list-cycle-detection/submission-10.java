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
    public boolean hasCycle(ListNode head) {
        //create a hash set
        //if you reach null, no cycle exists
        //if it is already in the set, there is a cycle, return true
        //use the other approach in next solution
        HashSet<ListNode> seen = new HashSer<>();
        ListNode current = head;
        while (current != null){
            if (seen.contains(current)){
                return true;
            }
            seen.add(current);
            current = current.next;
        }
        return false;
        
    }
}
