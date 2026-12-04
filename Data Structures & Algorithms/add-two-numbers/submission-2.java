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
        ListNode res = new ListNode(0);
        ListNode dump = res;
        int add = 0;
        while (l1 != null && l2 != null) {
            if (l1.val + l2.val + add < 10) {
                res.next = new ListNode(l1.val + l2.val + add);
                res = res.next;
                l1 = l1.next;
                l2 = l2.next;
                add = 0;
            } else {
                int q = (l1.val + l2.val + add) % 10;
                add = 1;
                res.next = new ListNode(q);
                res = res.next;
                l1 = l1.next;
                l2 = l2.next;
            }
        }

        if (add != 0) {
            while (l1 != null && l2 == null) {
                if (l1.val + add < 10) {
                    res.next = new ListNode(l1.val + add);
                    res = res.next;
                    l1 = l1.next;
                    add = 0;
                } else {
                    int q = (l1.val + add) % 10;
                    add = 1;
                    res.next = new ListNode(q);
                    res = res.next;
                    l1 = l1.next;
                }
            }
            while (l1 == null && l2 != null) {
                if (l2.val + add < 10) {
                    res.next = new ListNode(l2.val + add);
                    res = res.next;
                    l2 = l2.next;
                    add = 0;
                } else {
                    int q = (l2.val + add) % 10;
                    add = 1;
                    res.next = new ListNode(q);
                    res = res.next;
                    l2 = l2.next;
                }
            }
            while(add != 0){
                res.next = new ListNode(add);
                res = res.next;
                add = 0;
            }
        }

        res.next = l2 != null ? l2 : l1;

        return dump.next;
    }
}
