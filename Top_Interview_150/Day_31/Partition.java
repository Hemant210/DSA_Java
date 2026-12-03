package Top_Interview_150.Day_31;

public class Partition {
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

    public static ListNode partiotion_list(ListNode head, int x){
        ListNode lesshead = new ListNode(0);
        ListNode graterhead = new ListNode(0);
   
        ListNode less = lesshead;
        ListNode greater = graterhead;

        while (head != null) {
            if (head.val < x) {
                less.next = head;
                less = less.next;
            } else {
                greater.next = head;
                greater = greater.next;
            }

            head = head.next;
        }

        greater.next = null;
        less.next = graterhead.next;

        return lesshead.next;
    }

    public static void main(String[] args) {
        ListNode node = new ListNode(1);
        node.next = new ListNode(4);
        node.next.next = new ListNode(3);
        node.next.next.next = new ListNode(2);
        node.next.next.next.next = new ListNode(5);
        node.next.next.next.next.next = new ListNode(2);

        int x = 3;

        ListNode result = partiotion_list(node, x);

        System.out.print("Partitioned LinkList :- ");
        printList(result);
    }
}
