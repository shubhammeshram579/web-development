public class CustomQueueDemo {

    public static class CustomQueue {

        private int[] arr;
        private int front;
        private int rear;
        private int size;
        private int capacity;

        public CustomQueue(int capacity) {
            this.capacity = capacity;
            arr = new int[capacity];
            front = 0;
            rear = 0;
            size = 0;
        }

        // Add element
        public void enqueue(int value) {
            if (size == capacity) {
                System.out.println("Queue is full");
                return;
            }

            arr[rear] = value;
            rear = (rear + 1) % capacity; // FIX: Wrap around circular buffer
            size++;
        }

        // Remove element
        public int dequeue() {
            if (size == 0) {
                System.out.println("Queue is empty");
                return -1;
            }

            int value = arr[front];
            front = (front + 1) % capacity; // FIX: Wrap around circular buffer
            size--;

            return value;
        }

        // See front element
        public int peek() {
            if (size == 0) {
                System.out.println("Queue is empty");
                return -1;
            }

            return arr[front];
        }

        // Check empty
        public boolean isEmpty() {
            return size == 0;
        }

        // Get size
        public int size() {
            return size;
        }
    }

    public static void main(String[] args) {

        CustomQueue queue = new CustomQueue(5);

        queue.enqueue(10);
        queue.enqueue(20);
        queue.enqueue(30);

        System.out.println("Peek: " + queue.peek()); // 10

        System.out.println("Dequeued: " + queue.dequeue()); // 10
        System.out.println("Dequeued: " + queue.dequeue()); // 20

        System.out.println("Peek: " + queue.peek()); // 30

        System.out.println("Size: " + queue.size()); // 1

        // Testing circular wrap-around
        queue.enqueue(40);
        queue.enqueue(50);
        queue.enqueue(60); // Fills slots freed by dequeuing earlier
        queue.enqueue(70);

        System.out.println("Size after circular fills: " + queue.size()); // 5
    }
}