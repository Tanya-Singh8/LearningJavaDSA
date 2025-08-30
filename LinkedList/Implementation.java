package LinkedList;

public class Implementation {
    public static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
        }
    }

    public static class linkedlist {
        Node head = null;
        Node tail = null;

        void display() {
            Node temp = head;
            while (temp != null) {
                System.out.print(temp.data + " ");
                temp = temp.next;
            }
            System.out.println();

        }

        int size() {
            Node temp = head;
            int cnt = 0;
            while (temp != null) {
                cnt++;
                temp = temp.next;
            }
            return cnt;

        }

        void insertAtbeg(int val) {
            Node temp = new Node(val);
            if (head == null) {
                head = tail = temp;
            } else {
                temp.next = head;
                head = temp;
            }
        }

        void insertAtEnd(int val) {
            Node temp = new Node(val);
            if (head == null) {
                head = temp;
            } else {
                tail.next = temp;
            }
            tail = temp;
        }

        void insertAt(int pos, int val) {
            Node t = new Node(val);
            Node temp = head;
            if (pos == size()) {
                insertAtEnd(val);
                return;
            } else if (pos == 0) {
                insertAtbeg(val);
                return;
            } else if (pos < 0 && pos > size()) {
                System.out.println("Invalid input");
            }

            for (int i = 1; i < pos - 1; i++) {
                temp = temp.next;
            }
            t.next = temp.next;
            temp.next = t;

        }

        int getAt(int pos) {
            Node temp = head;
            for (int i = 1; i <= pos; i++) {
                temp = temp.next;
            }
            return temp.data;
        }

        void delAt(int pos) {
            Node temp = head;
            if (pos == 0) {
                head = head.next;
                return;
            }
            for (int i = 1; i <= pos - 1; i++) {
                temp = temp.next;
            }
            temp.next = temp.next.next;
            tail = temp; // for delet at end

        }

    }

    public static void main(String[] args) {
        linkedlist ll = new linkedlist();
        ll.insertAtEnd(4); // 4
        ll.insertAtEnd(5);
        ll.insertAtEnd(9); // 4->5->9
        // ll.display();
        ll.insertAtbeg(78); // 78->4->5->9
        // ll.display();
        ll.insertAt(4, 40); // 78->4->5->9->40
        // ll.display();
        System.out.println(ll.tail.data);
        ll.insertAt(0, 100); // 100->78->4->5->9->40
        ll.display();
        System.out.println(ll.getAt(1));
        ll.delAt(3); // 100->78->4->9->40
        ll.display();
        ll.delAt(4);
        ll.display();
        System.out.println(ll.tail.data);
        ll.delAt(0);
        ll.display();
        System.out.print(ll.head.data + "\n");

    }
}
