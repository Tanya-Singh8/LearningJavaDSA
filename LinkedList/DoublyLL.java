package LinkedList;

public class DoublyLL {
    public static class Node {
        int val;
        Node next;
        Node prev;

        Node(int val) {
            this.val = val;
        }
    }

    public static void main(String[] args) {
        // 4 10 12 17 19
        Node a = new Node(4);
        Node b = new Node(10);
        Node c = new Node(12);
        Node d = new Node(17);
        Node e = new Node(19);
        a.prev = null;
        a.next = b;
        b.prev = a;
        b.next = c;
        c.prev = b;
        c.next = d;
        d.prev = c;
        d.next = e;
        e.prev = d;
        e.next = null;
        display(a);
        diaplayrev(e);
        displayran(c);
        Node newhead = insertAthead(a, 35);
        display(newhead);
        insertAtTial(a, 90);
        display(a);
        insertAt(newhead, 2, 99);
        display(a);
        Node newHead = deleteAthead(a);
        display(newHead);
        deleteAttail(a);
        display(a);
        Node newdel = deleteAt(a, 3);
        display(newdel);
        reverseNode(a);

    }

    public static void display(Node a) {
        Node temp = a;
        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static void diaplayrev(Node tail) {
        Node temp = tail;
        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.prev;
        }
        System.out.println();
    }

    public static void displayran(Node random) {
        Node temp = random;
        // Move this temp back to head
        while (temp.prev != null) {
            temp = temp.prev;
        }

        // Now temp is back to head
        // Print the list
        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.next;
        }
        System.out.println();
    }

    public static Node insertAthead(Node head, int val) {
        Node temp = new Node(val);
        temp.next = head;
        head.prev = temp;
        head = temp;
        return head;
    }

    public static void insertAtTial(Node head, int val) {
        Node temp = head;
        Node t = new Node(val);
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = t;
        t.prev = temp;
    }

    public static void insertAt(Node head, int idx, int val) {
        Node t = new Node(val);
        Node temp = head;
        for (int i = 0; i < idx; i++) {
            if (head == null) {
                System.out.println("out of bound");
            }
            temp = temp.next;
        }
        t.next = temp.next;
        temp.next = t;

    }

    public static Node deleteAthead(Node head) {
        if (head == null) {
            return null;
        }
        // next node
        Node temp = head.next;
        if (temp != null) {
            temp.prev = null;
        }
        return temp;
    }

    public static void deleteAttail(Node head) {
        Node temp = head;
        if (head == null || head.next == null) {
            return;
        }
        while (temp.next != null) {
            temp = temp.next;
        }
        temp = temp.prev;
        temp.next = null;

    }

    public static Node deleteAt(Node head, int idx) {
        Node temp = head;
        if (head == null) {
            return null;
        }
        if (idx == 0) {
            return deleteAthead(head);
        }
        for (int i = 0; i < idx && temp != null; i++) {
            temp = temp.next;
        }
        if (temp == null)
            return head;
        if (temp.prev != null) {
            temp.prev.next = temp.next;
        }

        if (temp.next != null) {
            temp.next.prev = temp.prev;
        }
        return head;
    }

    public static void reverseNode(Node head) {
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        while (temp != null) {
            System.out.print(temp.val + " ");
            temp = temp.prev;
        }
        System.out.println();
    }

    public static void rverseaLl(String[] args) {

    }

}
