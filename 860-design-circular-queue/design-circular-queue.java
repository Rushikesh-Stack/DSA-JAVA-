
class MyCircularQueue {

    class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    Node front;
    Node rear;
    int count;
    int capacity;

    public MyCircularQueue(int k) {
        capacity = k;
        count = 0;
        front = null;
        rear = null;
    }

    // Insert element
    public boolean enQueue(int value) {

        if (isFull()) {
            return false;
        }

        Node newNode = new Node(value);

        if (front == null) {
            front = newNode;
            rear = newNode;
        } else {
            rear.next = newNode;
            rear = newNode;
        }

        count++;

        return true;
    }

    // Delete element
    public boolean deQueue() {

        if (isEmpty()) {
            return false;
        }

        front = front.next;
        count--;

        if (front == null) {
            rear = null;
        }

        return true;
    }

    // Get front element
    public int Front() {

        if (isEmpty()) {
            return -1;
        }

        return front.data;
    }

    // Get rear element
    public int Rear() {

        if (isEmpty()) {
            return -1;
        }

        return rear.data;
    }

    // Check empty
    public boolean isEmpty() {
        return count == 0;
    }

    // Check full
    public boolean isFull() {
        return count == capacity;
    }
}
