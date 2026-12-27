class MinStack {

    int arr[];
    int minArr[];
    int size;
    int top;

    public MinStack() {
        size = 30000;

        arr = new int[size];
        minArr = new int[size];

        top = -1;
    }

    public void push(int value) {

        if (top == size - 1) {
            return;
        }

        top++;

        arr[top] = value;

        if (top == 0) {
            minArr[top] = value;
        } 
        else {
            minArr[top] = Math.min(value, minArr[top - 1]);
        }
    }

    public void pop() {

        if (top == -1) {
            return;
        }

        top--;
    }

    public int top() {
        return arr[top];
    }

    public int getMin() {
        return minArr[top];
    }
}