class Node {
    int data;
    Node next;

    Node(int data) {
        this.data = data;
        this.next = null;
    }
}

class LinkedList {
    Node head;

    void add(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            return;
        }
        Node temp = head;
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
    }

    void show() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    // Insertion Sort
    void insertionSort() {
        Node sortedHead = null;      // nayi sorted list
        Node current = head;

        while (current != null) {
            Node nextNode = current.next;   // agla node yaad rakho

            // sorted list mein sahi jagah insert karo
            if (sortedHead == null || current.data < sortedHead.data) {
                current.next = sortedHead;
                sortedHead = current;
            } else {
                Node temp = sortedHead;
                while (temp.next != null && temp.next.data < current.data) {
                    temp = temp.next;
                }
                current.next = temp.next;
                temp.next = current;
            }

            current = nextNode;
        }

        head = sortedHead;
    }
}

public class InsertionSortLL {
    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        int[] arr = {40, 10, 30, 20, 50};
        for (int x : arr) ll.add(x);

        System.out.print("Before: ");
        ll.show();

        ll.insertionSort();

        System.out.print("After : ");
        ll.show();
    }
}