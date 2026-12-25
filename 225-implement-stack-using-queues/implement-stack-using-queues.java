class MyStack {

    int arr[];
    int front;
    int rear;
    int count;
    int capacity;


    public MyStack() 
    {
        capacity=100;
        arr=new int[capacity];
        front=0;
        rear=-1;
        count=0;
    }

    void enqueue(int x)
    {
        if(count==capacity)
        {
            System.out.println("Queue Overflow");
            return;
        }

        rear=(rear+1)% capacity;
        arr[rear]=x;
        count++;
    }

    int dequeue()
    {
        if(count==0)
        {
            System.out.println("Queue Empty");
            return -1;
        }

        int val=arr[front];
        front=(front+1) % capacity;
        count--;
        return val;
    }
    
    public void push(int x) 
    {
        int oldSize=count;
        enqueue(x);

        for(int i=0;i<oldSize;i++)
        {
            int temp=dequeue();
            enqueue(temp);
        }  
    }
    
    public int pop() 
    {
        return dequeue();
    }
    
    public int top() 
    {
        return arr[front];
    }
    
    public boolean empty() {
        return count==0;
    }
}

/**
 * Your MyStack object will be instantiated and called as such:
 * MyStack obj = new MyStack();
 * obj.push(x);
 * int param_2 = obj.pop();
 * int param_3 = obj.top();
 * boolean param_4 = obj.empty();
 */