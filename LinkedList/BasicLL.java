package LinkedList;

public class BasicLL {
    public static class Node {
        int data;
        Node next;

        // 5->6->8->9
        Node(int data) {
            this.data = data;
        }
    }

    public static void display(Node head) {
        while (head != null) {
            System.out.print(head.data + " ");
            head = head.next;
        }
    }

    public static void displayRec(Node head) {
        if (head == null)
            return;
        System.out.print(head.data + " ");
        display(head.next);
    }

    public static void main(String[] args) {
        Node a = new Node(5);
        System.out.println(a);
        Node b = new Node(6);
        Node c = new Node(8);
        Node d = new Node(9);

        a.next = b; // 5->6
        System.out.println(a);
        b.next = c; // 5->6->8
        c.next = d; // 5->6->8->9
        // d.next = null; // 5->6->8->9

        System.out.println(a.data);
        // System.out.println(b.data); or
        System.out.println(a.next.data);
        System.out.println(a.next.next.data);
        System.out.println(a.next.next.next.data);

        Node temp = a;
        // for (int i = 0; i < 4; i++) {
        // System.out.println(temp.data);
        // temp = temp.next;
        // }

        System.out.println("Printing using while loop");
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
        display(a);
        displayRec(a);
    }
}
