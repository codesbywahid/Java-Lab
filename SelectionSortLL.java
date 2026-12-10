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

    // Selection Sort
    void selectionSort() {
        Node current = head;

        while (current != null) {
            // baaki list mein sabse chhota dhoondo
            Node smallest = current;
            Node temp = current.next;

            while (temp != null) {
                if (temp.data < smallest.data) {
                    smallest = temp;
                }
                temp = temp.next;
            }

            // agar chhota mila to data swap karo
            if (smallest != current) {
                int t = current.data;
                current.data = smallest.data;
                smallest.data = t;
            }

            current = current.next;
        }
    }
}

public class SelectionSortLL {
    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        int[] arr = {40, 10, 30, 20, 50};
        for (int x : arr) ll.add(x);

        System.out.print("Before: ");
        ll.show();

        ll.selectionSort();

        System.out.print("After : ");
        ll.show();
    }
}