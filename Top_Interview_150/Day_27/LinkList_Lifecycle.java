package Top_Interview_150.Day_27;

public class LinkList_Lifecycle {
    static class ListNode {
        int val;
        ListNode next;

        ListNode(int x){
            val = x;
            next = null;
        }
    }

    public static boolean Is_Cycle(ListNode head){
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                return true;
            }
        }

        return false;
    }

    public static void main(String[] args) {
        ListNode head = new ListNode(3);
        head.next = new ListNode(2);
        head.next.next = new ListNode(0);
        head.next.next.next = new ListNode(-4);

        // pos = 1 means last node (-4) points back to node at index 1 (value 2)
        head.next.next.next.next = head.next;

        System.out.println(Is_Cycle(head));

    }
}
