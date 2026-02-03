public class Queue_Using_Array {
static class Queue{
    int arr[];
    int size;
    int rear = -1;
    
    Queue(int data){
        arr = new int[data];
        this.size = data;
    }
    boolean isFull(){
        return rear == size - 1;
    }   
    boolean isEmpty(){
        return rear == -1;
    }   
    void enqueue(int data){
        if(isFull()){
            System.out.println("Queue is Full");
            return;
        }
        rear++;
        arr[rear] = data;
    }   
    int dequeue(){
        if(isEmpty()){
            System.out.println("Queue is Empty");
            return -1;
        }
        int front = arr[0];
        for(int i = 0; i < rear; i++){
            arr[i] = arr[i + 1];
        }
        rear--;
        return front;
    }
    int peek(){
        if(isEmpty()){
            System.out.println("Queue is Empty");
            return -1;
        }
        return arr[0];
    }   
 void display(){
        if(isEmpty()){
            System.out.println("Queue is Empty");
            return;
        }   
        System.out.print("Queue: ");
        for(int i = 0; i <= rear; i++){
            System.out.print(arr[i] + " ");
        }   
        System.out.println();
    }   
}
}
class Main {
    public static void main(String[] args) {
        Queue_Using_Array.Queue q = new Queue_Using_Array.Queue(5);
        q.enqueue(10);
        q.enqueue(20);
        q.enqueue(30);
        q.enqueue(40);
        q.enqueue(50);
        q.enqueue(60);
        System.out.println(q.dequeue());
        System.out.println(q.dequeue());
        System.out.println(q.peek());
        q.display();
        q.enqueue(70);
        q.display();
        System.out.println(q.dequeue());
        q.display();    
    }
}