class Stack1{
    static class Node{
        int data;
        Node next; 

        Node(int data){
            this.data = data;
            this.next = null;
        }
    }
    }
    class Stack{
       public static Stack1.Node head;
       public boolean isEmpty(){
        return head == null;
       }
       public Stack()
       {
        head = null;
       }
       public void push (int data){
        Stack1.Node newNode = new Stack1.Node(data);
        if(isEmpty()){
            head = newNode;
        }
        else{
            newNode.next = head;
            head = newNode;
        }
      }
      public int pop(){
        if(isEmpty()){
            head = null;
            return -1; // Stack is empty
        }
        int top = head.data;
        head = head.next;
        return top;
    }
        public int peek(){
        if(isEmpty()){
            return -1; // Stack is empty
        }
        return head.data;
    }

    public static void main(String[] args) {

        Stack stack = new Stack();
        stack.push(10);
        stack.push(20);
        stack.push(30);
        stack.pop();
        while (!stack.isEmpty()) {
            // Print all elements in stack
            Stack1.Node current = Stack.head;
            System.out.print("All elements in stack: ");
            while (current != null) {
                System.out.print(current.data + " ");
                current = current.next;
            }
            System.out.println();
            System.out.println("Popped element is: " + stack.pop());
            System.out.println("Top element is: " + stack.peek());
        }
    }
}