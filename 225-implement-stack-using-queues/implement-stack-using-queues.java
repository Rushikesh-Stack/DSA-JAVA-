
class MyStack {

    int arr[];
    int front, rear;
    int count;
    int capacity;

    MyStack() {
        capacity = 100;
        arr = new int[capacity];

        front = 0;
        rear = -1;
        count = 0;
    }

    // Queue: Enqueue
    void enqueue(int x) {
        rear = (rear + 1) % capacity;
        arr[rear] = x;
        count++;
    }

    // Queue: Dequeue
    int dequeue() {
        int val = arr[front];
        front = (front + 1) % capacity;
        count--;
        return val;
    }

    // Stack: Push
    public void push(int x) {

        int oldSize = count;

        enqueue(x);

        for (int i = 0; i < oldSize; i++) {
            int temp = dequeue();
            enqueue(temp);
        }
    }

    // Stack: Pop
    public int pop() {
        return dequeue();
    }

    // Stack: Top
    public int top() {
        return arr[front];
    }

    // Stack: Empty
    public boolean empty() {
        return count == 0;
    }
}
