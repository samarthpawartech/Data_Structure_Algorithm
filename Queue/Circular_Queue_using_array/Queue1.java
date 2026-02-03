public class Queue1{
    static class Queue{
        int arr[];
        int front = -1;
        int rear = -1;
        int size;

        Queue(int size)
    {
        arr = new int[size];
        this.size = size;
    }
        boolean isFull() 
        {
            return (rear + 1) % size == front;
        }
        boolean isEmpty()
        {
            return front == -1 && rear == -1;
        }
    // Enqueue operation

    void add(int data)
    {
        if((isFull()))
        {
            System.out.println("Queue is full");
            return;
        }
        if(front == -1 )
        {
            front = 0;
        }
        rear = (rear + 1) % size;
        arr[rear] = data;
    }
    
    // Dequeue operation
    int remove()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return -1;
        }   
        int data = arr[front];
        // only one element is present
        if(front == rear)
        {
            front = -1;
            rear = -1;
        }
        else
        {
            front = (front + 1) % size;
        }
        return data;
    }

    //peek operation
    int peek()
    {
        if(isEmpty())
        {
            System.out.println("Queue is empty");
            return -1;
        }
        return arr[front];

    }
        
    }
    public static void main(String[] args) {
        Queue q = new Queue(5);
        q.add(1);
        q.add(2);
        q.add(3);
        q.add(4);
        q.add(5);
        q.add(6);
        System.out.println(q.remove());
        q.add(7);
        System.out.println(q.peek());
        q.add(8);
        while (!q.isEmpty()) {
            System.out.println(q.remove());
            System.out.println(q.peek());
        }
}
}