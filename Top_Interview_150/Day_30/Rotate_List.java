package Top_Interview_150.Day_30;

public class Rotate_List {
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

    public static void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val + (head.next != null ? " -> " : ""));
            head = head.next;
        }
        System.out.println();
    }

    public static ListNode rotatelist(ListNode head, int k){
        if(head == null || head.next == null || k == 0) return head;

        ListNode current = head;
        int length = 1;
        while (current.next != null) {
            current = current.next;
            length++;
        }

        current.next = head;

        int nexttailposition = length - (k % length);

        ListNode tail = head;
        for(int i = 1; i < nexttailposition; i++){
            tail = tail.next;
        }

        ListNode newhead = tail.next;
        tail.next = null;

        return newhead;
    }
    public static void main(String[] args) {
        ListNode node = new ListNode(1);
        node.next = new ListNode(2);
        node.next.next = new ListNode(3);
        node.next.next.next = new ListNode(4);
        node.next.next.next.next = new ListNode(5);

        ListNode result = rotatelist(node, 2);

        System.out.print("Roate LinkList :- ");
        printList(result);
    }
}
