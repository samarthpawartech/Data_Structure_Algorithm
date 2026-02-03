class Node{
    int Data;
    Node Next;
 
    Node(int Data)
    {
        this.Data = Data;
        this.Next = null;
    }
}
class LL{
    Node head = null;
    public void AddFrist(int data)
    {
        Node Newnode = new Node(data);
        if( head==null)
        {
            head = Newnode;
            return;
        }
        Newnode.Next = head;
        head = Newnode;
    }
    public void AddLast(int data)
    {
        Node Newnode = new Node(data);
        if(head==null)
        {
            head = Newnode;
            return;
        }
        Node temp = head;
        while(temp.Next!=null)
        {
            temp = temp.Next;
        }
        temp.Next = Newnode;
    }
    public void DeleteFirst()
    {
        if(head == null)
        {
            System.out.println("List is empty");
            return;
        }
        head = head.Next;
    }
    public void DeleteLast()
    {
        if(head == null)
        {
            System.out.println("List is empty");
            return;
        }
        if(head.Next == null)
        {
            head = null;
            return;
        }
        Node temp = head;
        while(temp.Next != null && temp.Next.Next != null)
        {
            temp = temp.Next;
        }
        temp.Next = null;
    }

    public void Print()
    {
        if(head == null)
        {
            System.out.println("List is empty");
            return;
        }
        Node temp = head;
        while(temp!=null)
        {
            System.out.print(temp.Data + " ");
            temp = temp.Next;
        }
        System.out.println("null");
    
    }
}
public class deletion {
    public static void main(String[] args) {
        LL list = new LL();
        list.AddFrist(10);
        list.AddFrist(10);
        list.AddLast(30);
        list.AddLast(40);
        list.DeleteFirst();
        list.DeleteLast();
        list.Print();
    }
} 