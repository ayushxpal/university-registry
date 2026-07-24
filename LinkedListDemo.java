class Node {
    int data;
    Node next;

    public Node(int data) {
        this.data = data;
        this.next = null;
    }
}

public class LinkedListDemo {
    // Helper method to print the linked list
    public static void printList(Node head) {
        Node current = head;
        while (current != null) {
            System.out.print(current.data + " -> ");
            current = current.next; // Move to the next node
        }
        System.out.println("null");
    }

    public static void main(String[] args) {
        // 1. Manually create three nodes
        Node node10 = new Node(10);
        Node node20 = new Node(20);
        Node node30 = new Node(30);

        // 2. Link them together (head is node10)
        Node head = node10;
        node10.next = node20; // 10 -> 20
        node20.next = node30; // 20 -> 30 (List is now: 10 -> 20 -> 30 -> null)

        System.out.println("--- Original List ---");
        printList(head);

        // --- PART 3: Insertion of Node 15 between 10 and 20 ---
        System.out.println("\n--- Inserting 15 between 10 and 20 ---");
        Node node15 = new Node(15);

        // Step 1: Connect the new node (15) to the rest of the list (20)
        node15.next = node10.next; 

        // Step 2: Update the previous node (10) to point to the new node (15)
        node10.next = node15;

        printList(head);

        // --- PART 4: Deletion of Node 20 ---
        System.out.println("\n--- Deleting 20 dynamically ---");
        // To bypass 20, we make its previous node (15) point to whatever 20 is pointing to (30)
        node15.next = node20.next; 

        printList(head);
    }
}
