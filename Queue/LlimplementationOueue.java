package Queue;

public class LlimplementationOueue {
    public static class node {
        int val;
        node next;

        node(int val) {
            this.val = val;
        }
    }

    public static class queuell {
        node head = null;
        node tail = null;
        int size = 0;

        public void add(int x) {
            node temp = new node(x);
            if (size == 0) {
                head = tail = temp;
            } else {
                tail.next = temp;
                tail = temp;
            }
            size++;
        }

        public int peek() {
            if (size == 0) {
                System.out.println("queue is empty");
                return -1;
            }
            return head.val;
        }

        public int remove() {
            if (size == 0) {
                System.out.println("queue is empty");
                return -1;
            }
            int x = head.val;
            head = head.next;
            size--;
            return x;
        }

        public void displayll() {
            if (size == 0) {
                System.out.println("queue is empty");
                return;
            }
            node temp = head;
            while (temp != null) {
                System.out.print(temp.val + " ");
                temp = temp.next;
            }
            System.out.println();
        }

        public boolean isempty() {
            if (size == 0)
                return true;
            else
                return false;
        }
    }

    public static void main(String[] args) {
        queuell q1 = new queuell();
        q1.displayll();
        q1.add(9);
        q1.add(4);
        q1.add(5);
        q1.add(7);
        q1.displayll();
        System.out.println(q1.peek());
        q1.remove();
        q1.displayll();
        System.out.println(q1.size);
    }
}
