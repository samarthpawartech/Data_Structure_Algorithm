class Node
{
    String Data;
    Node Next;

    Node(String data)
    {
        this.Data = data;
        this.Next = null;
    }
}
class LL{
    Node head; // Add this line to declare head

    public void AddFrist(String data)
    {
        Node NewNode = new Node(data);
        if(head == null)
        {
            head = NewNode;
            return;

        }

        NewNode.Next = head;
        head = NewNode;
    }

    public void AddLast(String data)
    {
        Node NewNode = new Node(data);
        if(head == null)
        {
            head = NewNode;
            return;
        }
        Node curr = head;
        while(curr.Next != null)
        {
            curr = curr.Next;
        }
        curr.Next = NewNode;
    }
    public void PrintList()
    {
        Node curr = head;
        if(head == null)
        {
            System.out.println("List is empty");
        }
        while(curr != null)
        {
            System.out.print(curr.Data + " ");
            curr = curr.Next;
        }
        System.out.println("null");
    }
}
public class Singley_linked_list1 {
public static void main(String[] args) {
    LL list = new LL();
    list.AddFrist("Hello");
    list.AddFrist("World");
    list.AddLast("Bye");
    list.PrintList();
}
}