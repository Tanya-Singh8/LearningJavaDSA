package LinkedList;

public class CircularLL {
    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    void circularLL(Node head) {
        if (head == null)
            return;
        Node temp = head;
        do {
            System.out.print(temp.data + " ");
            temp = temp.next;

        } while (temp != head);
        System.out.println();
    }

    public static void main(String[] args) {
        CircularLL list = new CircularLL();
        Node a = list.new Node(5);
        Node b = list.new Node(20);
        Node c = list.new Node(19);

        a.next = b;
        b.next = c;
        c.next = a;

        list.circularLL(a);

    }
}
