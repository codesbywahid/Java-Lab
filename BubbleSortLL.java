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

    // add at end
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

    // print list
    void show() {
        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("null");
    }

    // Bubble Sort
    void bubbleSort() {
        if (head == null || head.next == null) return;

        boolean swapped = true;
        while (swapped) {
            swapped = false;
            Node current = head;

            while (current.next != null) {
                if (current.data > current.next.data) {
                    // swap data
                    int temp = current.data;
                    current.data = current.next.data;
                    current.next.data = temp;
                    swapped = true;
                }
                current = current.next;
            }
        }
    }
}

public class BubbleSortLL {
    public static void main(String[] args) {
        LinkedList ll = new LinkedList();
        int[] arr = {40, 10, 30, 20, 50};
        for (int x : arr) ll.add(x);

        System.out.print("Before: ");
        ll.show();

        ll.bubbleSort();

        System.out.print("After : ");
        ll.show();
    }
}