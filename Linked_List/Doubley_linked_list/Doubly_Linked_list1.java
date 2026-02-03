import java.util.Scanner;
// Node Creation
class Node {
    int Data;
    Node Next;
    Node Prev;

    Node(int Data)
    {
        this.Data = Data;
        this.Next = null;
        this.Prev = null;
    }

}
class DoublyLinkedList {
    Node head;
    void insertAtBeginning(int data) {
        Node newnode = new Node(data);
        if(head == null)
        {
            head = newnode;
        } else {
            head.Prev = newnode;
            newnode.Next = head;
            head = newnode;
        }
        System.out.println("Node inserted at the beginning");
    }
    void insertAtEnd(int data)
    {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
        } else {
            Node temp = head;
            while(temp.Next != null) {
                temp = temp.Next;
            }
            temp.Next = newNode;
            newNode.Prev = temp;
        }
    }
    void deleteFromBeginning() {
        if(head == null)
        {
            System.out.println("List is empty");
            return;
        } else {
            head = head.Next;
            if (head != null) {
                head.Prev = null;
            }
        }
        System.out.println("Node deleted from the beginning");
    }
    void deleteFromEnd() {
        if (head == null) {
            System.out.println("List is empty");
        } else if (head.Next == null) {
            head = null;
            System.out.println("Last node deleted");
        } else {
            Node temp = head;
            while (temp.Next != null) {
                temp = temp.Next;
            }
            temp.Prev.Next = null;
            System.out.println("Node deleted from the end");
        }
    }

    void displayList() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.Data + " ");
            temp = temp.Next;
        }
        System.out.println();
    }
}

 class Doubly_Linked_list1
 {
    public static void main(String[] args) {
        System.out.println("Doubly Linked List Implementation");

        DoublyLinkedList list = new DoublyLinkedList();

        System.out.println("Press 1 to insert at the beginning");
        System.out.println("Press 2 to insert at the end");
        System.out.println("Press 3 to delete from the beginning");
        System.out.println("Press 4 to delete from the end");
        System.out.println("Press 5 to display the list");
        System.out.println("Press 6 to exit");
  Scanner scanner = new Scanner(System.in);
  while (true) {
        System.out.println("Enter your choice: ");
        int choice = scanner.nextInt();
        
        switch (choice)
        {
            case 1:
                System.out.println("Inserting at the beginning");
                System.out.print("Enter value to insert: ");
                int valueBegin = scanner.nextInt();
                list.insertAtBeginning(valueBegin);
                break;
            case 2:
                System.out.println("Inserting at the end");
                System.out.print("Enter value to insert: ");
                int valueEnd = scanner.nextInt();
                list.insertAtEnd(valueEnd);
                break;
            case 3:
                System.out.println("Deleting from the beginning");
                list.deleteFromBeginning();
                break;
            case 4:
                System.out.println("Deleting from the end");
                 list.deleteFromEnd();
                break;
            case 5:
                list.displayList();
                break;
            case 6:
                System.out.println("Exiting");
                scanner.close();
                System.exit(0);
                break;
            default:
                System.out.println("Invalid choice");
        }
  }  

}

 }