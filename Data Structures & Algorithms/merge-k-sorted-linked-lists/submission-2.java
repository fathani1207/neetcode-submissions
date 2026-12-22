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
    public ListNode mergeKLists(ListNode[] lists) {
        Queue<ListNode> queue = new ArrayDeque<>();

        for (ListNode l : lists) {
            if (l != null) {
                queue.offer(l);
            }
        }

        while (queue.size() >= 1) {
            if (queue.size() == 1) {
                return queue.peek();
            }

            ListNode merged = merge(queue.poll(), queue.poll());
            queue.offer(merged);
        }
        return null;
    }

    public ListNode merge(ListNode list1, ListNode list2) {
        ListNode result = new ListNode();
        ListNode dump = result;
        while (list1 != null && list2 != null) {
            if (list1.val < list2.val) {
                result.next = new ListNode(list1.val);
                list1 = list1.next;
            } else {
                result.next = new ListNode(list2.val);
                list2 = list2.next;
            }
            result = result.next;
        }

        result.next = (list2 != null) ? list2 : list1;

        return dump.next;
    }
}