// Custom Linked List Implementation
public class MyLinkedList {
    
    // Node class (inner class)
    private static class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head; // head of the list

    // Insert a new node at the end
    public void add(int data) {
        Node newNode = new Node(data);

        if (head == null) {  // if list is empty
            head = newNode;
            return;
        }

        Node current = head;
        while (current.next != null) {  // move to last node
            current = current.next;
        }
        current.next = newNode; // link last node to new node
    }

    // Insert at the beginning
    public void addFirst(int data) {
        Node newNode = new Node(data);
        newNode.next = head;
        head = newNode;
    }

    // Delete a node by value
    public void remove(int data) {
        if (head == null) return;

        // If head node itself holds the value
        if (head.data == data) {
            head = head.next;
            return;
        }

        Node current = head;
        while (current.next != null && current.next.data != data) {
            current = current.next;
        }

        if (current.next != null) {
            current.next = current.next.next;
        }
    }

    // Print the linked list
    public void printList() {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next;
        }
        System.out.println("null");
    }

    // Search for a value
    public boolean contains(int data) {
        Node current = head;
        while (current != null) {
            if (current.data == data) return true;
            current = current.next;
        }
        return false;
    }

    // Get the size of the list
    public int size() {
        int count = 0;
        Node current = head;
        while (current != null) {
            count++;
            current = current.next;
        }
        return count;
    }

    // Main method to test
    public static void main(String[] args) {
        MyLinkedList list = new MyLinkedList();

        list.add(10);
        list.add(20);
        list.add(30);
        list.addFirst(5);

        list.printList(); // 5 -> 10 -> 20 -> 30 -> null

        list.remove(20);
        list.printList(); // 5 -> 10 -> 30 -> null

        System.out.println("List contains 30? " + list.contains(30));
        System.out.println("Size of list: " + list.size());
    }
}
