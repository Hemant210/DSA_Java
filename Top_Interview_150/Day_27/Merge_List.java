package Top_Interview_150.Day_27;

public class Merge_List {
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

    public static ListNode mergerlist(ListNode list1, ListNode list2){
        if(list1 == null) return list2;
        if(list2 == null) return list1;
        
        if (list1.val <= list2.val) {
            list1.next = mergerlist(list1.next, list2);
            return list1;
        } else {
            list2.next = mergerlist(list1, list2.next);
            return list2;
        }
    }

    public static void printlist(ListNode node){
        while (node != null) {
            System.out.println(node.val + (node.next != null ? " -> " : ""));
            node = node.next;
        }

        System.out.println();
    }

    public static void main(String[] args) {
        ListNode head = new ListNode(1);
        head.next = new ListNode(2);
        head.next.next = new ListNode(4);

        ListNode head1 = new ListNode(1);
        head1.next = new ListNode(3);
        head1.next.next = new ListNode(4);

        ListNode result = mergerlist(head, head1);

        printlist(result);
    }
}
