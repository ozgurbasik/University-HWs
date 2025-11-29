public class CircularDoublyLinkedList {
    private Node head, tail;

    public CircularDoublyLinkedList() {
        this.head = this.tail = null;
    }

    // Insert at the head
    public void insert(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = tail = newNode;
            head.next = head;
            head.prev = head;
        } else {
            newNode.next = head;
            newNode.prev = tail;
            tail.next = newNode;
            head.prev = newNode;
            head = newNode;
        }
    }

    // Display the linked list
    public void display() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        Node current = head;

        do {
            System.out.print(current.data + " ");
            current = current.next;
        } while (current != head);

        System.out.println();
    }

    // Delete a node by value
    public void delete(int data) {
        if (head == null) {
            return;
        }

        Node current = head;

        do {
            if (current.data == data) {
                if (head == tail) {
                    head = tail = null;
                } else {
                    current.prev.next = current.next;
                    current.next.prev = current.prev;

                    if (current == head) {
                        head = current.next;
                    } else if (current == tail) {
                        tail = current.prev;
                    }
                }
                return;
            }

            current = current.next;
        } while (current != head);
    }
    public boolean search(int data) {
        if (head == null) {
            return false;
        }

        Node current = head;

        do {
            if (current.data == data) {
                return true; // Value found
            }

            current = current.next;
        } while (current != head);

        return false; // Value not found
    }
}