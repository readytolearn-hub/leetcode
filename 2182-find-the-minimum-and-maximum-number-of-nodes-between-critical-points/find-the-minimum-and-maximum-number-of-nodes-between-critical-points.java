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
    public int[] nodesBetweenCriticalPoints(ListNode head) {

        int[] ans = {-1, -1};

        // Need at least 3 nodes to have a critical point
        if (head == null || head.next == null || head.next.next == null) {
            return ans;
        }

        ListNode prev = head;
        ListNode curr = head.next;

        int position = 2;

        int first = -1;
        int last = -1;

        int minDistance = Integer.MAX_VALUE;

        while (curr.next != null) {

            // Check if curr is a critical point
            boolean isMax = curr.val > prev.val && curr.val > curr.next.val;
            boolean isMin = curr.val < prev.val && curr.val < curr.next.val;

            if (isMax || isMin) {

                // First critical point
                if (first == -1) {
                    first = position;
                } 
                else {
                    // Distance from previous critical point
                    minDistance = Math.min(minDistance, position - last);
                }

                // Update latest critical point
                last = position;
            }

            prev = curr;
            curr = curr.next;
            position++;
        }

        // Fewer than 2 critical points
        if (first == last) {
            return ans;
        }

        ans[0] = minDistance;
        ans[1] = last - first;

        return ans;
    }
}