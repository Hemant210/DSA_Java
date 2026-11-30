package Top_Interview_150.Day_28;

public class Reverse_LinkedList_II {
    public static class ListNode {
        int val;
        ListNode next;

        ListNode() {
        }

        ListNode(int val) {
            this.val = val;
        }

        ListNode(int val, ListNode next) {
            this.val = val;
            this.next = next;
        }
    }

    public static void printlist(ListNode node) {
        while (node != null) {
            System.out.println(node.val + (node.next != null ? " -> " : ""));
            node = node.next;
        }

        System.out.println();
    }

    public static ListNode reverseList(ListNode head, int left, int right){
        if(head == null || left == right) return head; 
        
        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;

        for(int i = 1; i < left; i++){
            prev = prev.next;
        }

        ListNode start = prev.next;
        ListNode last = start.next;

        for(int i = 0; i < right - left; i++){
            start.next = last.next;
            last.next = prev.next;
            prev.next = last;
            last = start.next;
        }

        return dummy.next;
    }
    public static void main(String[] args) {
        ListNode node = new ListNode(1);
        node.next = new ListNode(2);
        node.next.next = new ListNode(3);
        node.next.next.next = new ListNode(4);
        node.next.next.next.next = new ListNode(5);

        int left = 2;
        int right = 4;

        ListNode result = reverseList(node, left, right);
        printlist(result);
    }
}
