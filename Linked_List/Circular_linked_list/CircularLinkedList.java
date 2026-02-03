// Node class
class Node {
    int data;
    Node next;

    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}

// Circular Linked List class
public class CircularLinkedList {
    Node head = null;
    Node tail = null;

    // Insert a node at the end
    public void insert(int data) {
        Node newNode = new Node(data);
        
        if (head == null) {
            head = newNode;
            tail = newNode;
            newNode.next = head;  // Point to itself
        } else {
            tail.next = newNode;
            tail = newNode;
            tail.next = head;  // Maintain circular link
        }
    }

    // Delete a node from the beginning
    public void delete() {
        if (head == null) {
            System.out.println("List is empty!");
        } else if (head == tail) {
            head = null;
            tail = null;
        } else {
            head = head.next;
            tail.next = head;
        }
    }

    // Display the list
    public void display() {
        if (head == null) {
            System.out.println("List is empty!");
            return;
        }

        Node temp = head;
        do {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        } while (temp != head);
        System.out.println("(Back to head)");
    }

    // Main method
    public static void main(String[] args) {
        CircularLinkedList cll = new CircularLinkedList();

        cll.insert(10);
        cll.insert(20);
        cll.insert(30);
        cll.insert(40);

        System.out.println("Circular Linked List:");
        cll.display();

        System.out.println("\nAfter deleting one node:");
        cll.delete();
        cll.display();
    }
}
