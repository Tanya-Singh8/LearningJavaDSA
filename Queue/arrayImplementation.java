package Queue;

public class arrayImplementation {
    public static class Queue {
        int r = -1;
        int f = -1;
        int size = 0;
        int[] arr = new int[5];

        public void add(int val) {
            if (r == arr.length) {
                System.out.println("queue if full");
                return;
            }

            if (f == -1) {
                f = r = 0;
                arr[f] = val;
            } else {
                arr[++r] = val;
            }

            size++;
        }

        public int remove() {

            if (size == 0) {
                System.out.println("queue if empty");
            }

            f++;
            size--;
            return arr[f - 1];
        }

        public int peek() {

            if (size == 0) {
                System.out.println("queue if empty");
                return -1;
            }

            return arr[f];
        }

        public boolean isEmpty() {
            if (size == 0)
                return true;
            else
                return false;
        }

        public void display() {

            if (size == 0) {
                System.out.println("queue if empty");
                return;
            } else {
                for (int i = f; i <= r; i++) {
                    System.out.print(arr[i] + " ");
                }
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Queue q = new Queue();
        q.display();
        q.add(4);
        q.add(7);
        q.add(5);
        q.add(8);
        q.display();
        q.remove();
        q.display();
        System.out.println(q.peek());
        System.out.println(q.size);
    }
}
