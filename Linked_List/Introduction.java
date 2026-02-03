class Node{
    int data;
    Node next;

    Node (int data){
        this.data = data;
        this.next=null;
    }
}
class Linkedlist{
    Node head;

    public void add(int data)
    {
        Node newNode = new Node(data);
        if(head==null)
        {
            head = newNode;
        }
        else{
            Node temp = head;

            while(temp.next!= null)
            {
                temp = temp.next;
            }
            temp.next=newNode;
        }
    }
   public void Display()
   {
    Node temp = head;
    if(temp == null)
    {
        System.out.println("List Is Empty");
    }
    else{
        while (temp!= null)
        {

            System.out.print(temp.data+"->");
            temp = null;


        }
    }
   }
}
public class Introduction {
public static void main(String[] args) {
    Linkedlist list = new Linkedlist();
    list.add(100);
    list.add(202);
    list.add(203);
    list.Display();
}
}