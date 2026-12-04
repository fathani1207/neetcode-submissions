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
        Map<String, Integer> map = new HashMap<>();
        ListNode curr = head;
        while(curr != null){
            if(map.containsKey(curr.toString())){
                return true;
            } else {
                map.put(curr.toString(), 1);
            }
            curr = curr.next;
        }
        return false;
    }
}
