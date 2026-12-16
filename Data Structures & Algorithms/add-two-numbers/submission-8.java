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
        //We're going to sequentially progress throughout the nodes, adding them to create result nodes. 
        //Just like column method, any remainders carry over to the next node.
        ListNode temp = new ListNode(-1);
        ListNode current = temp;
        int rem = 0;
        while (l1 != null || l2 != null) {
            int v1 = (l1 == null) ? 0 : l1.val;
            int v2 = (l2 == null) ? 0 : l2.val;
            current.next = new ListNode((v1 + v2 + rem) % 10);
            current = current.next;
            if (l1 != null) l1 = l1.next;
            if (l2 != null) l2 = l2.next;
            rem = (v1 + v2 + rem) / 10;
        }
        if (rem != 0) current.next = new ListNode(rem);
        return temp.next;
    }

    public ListNode oldSolution(ListNode l1, ListNode l2) {
        long sum = intoInteger(l1) + intoInteger(l2);
        if (sum == 0) return new ListNode(0);
        ListNode lr = new ListNode(-1);
        ListNode temp = lr;
        System.out.println(sum);
        while (sum > 0) {
            temp.next = new ListNode((int) sum % 10);
            sum = sum / 10;
            temp = temp.next;
        }
        return lr.next;
    }
    
    //Cool thing I learned - i++ is post-increment whereas ++i is pre-increment.
    public long intoInteger(ListNode l) {
        long sum = 0;
        int order = 0;
        while (l != null) {
            sum += l.val * Math.pow(10, order++);
            l = l.next;
        }
        System.out.println(sum);
        return sum;
    }
}
