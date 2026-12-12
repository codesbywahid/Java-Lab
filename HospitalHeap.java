import java.util.Scanner;
class Patient {
    String patientID;
    String patientName;
    int priority;

    Patient(String patientID, String patientName, int priority) {
        this.patientID = patientID;
        this.patientName = patientName;
        this.priority = priority;
    }

    void show() {
        System.out.println(patientID + "\t" + patientName + "\t" + priority);
    }
}

public class HospitalHeap {

    static int MAX = 20;
    static Patient[] heap = new Patient[MAX];
    static int size = 0;

    static void swap(Patient[] arr, int i, int j) {
        Patient temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    // Upward heapify 
    static void insert(Patient p) {
        if (size == MAX) {
            System.out.println("Heap Overflow! Cannot add more patients.");
            return;
        }
        heap[size] = p;
        int i = size;
        size++;

        while (i > 0) {
            int parent = (i - 1) / 2;
            if (heap[i].priority > heap[parent].priority) {
                swap(heap, i, parent);
                i = parent;
            } else {
                break;
            }
        }
    }

    //Downward heapify
    static void heapifyDown(Patient[] arr, int n, int i) {
        while (true) {
            int left = 2 * i + 1;
            int right = 2 * i + 2;
            int largest = i;

            if (left < n && arr[left].priority > arr[largest].priority) {
                largest = left;
            }
            if (right < n && arr[right].priority > arr[largest].priority) {
                largest = right;
            }

            if (largest != i) {
                swap(arr, i, largest);
                i = largest;
            } else {
                break;
            }
        }
    }

    // Treat (remove) the highest priority patient
    static void treatPatient() {
        if (size == 0) {
            System.out.println("Heap Underflow! No patients to treat.");
            return;
        }
        Patient top = heap[0];
        System.out.println("Treating patient:");
        top.show();

        heap[0] = heap[size - 1];
        heap[size - 1] = null;
        size--;

        heapifyDown(heap, size, 0);
    }

    // Show highest priority 
    static void peek() {
        if (size == 0) {
            System.out.println("Heap Underflow! No patients in the heap.");
            return;
        }
        System.out.println("Highest priority patient:");
        heap[0].show();
    }

    // Display all patients in heap order
    static void display() {
        if (size == 0) {
            System.out.println("No patients in the heap.");
            return;
        }
        System.out.println("ID\tName\tPriority");
        for (int i = 0; i < size; i++) {
            heap[i].show();
        }
    }

    // Heap sort on a copy of the heap
    static void heapSort() {
        if (size == 0) {
            System.out.println("No patients to sort.");
            return;
        }

        // make a copy so the original heap is not changed
        Patient[] copy = new Patient[size];
        for (int i = 0; i < size; i++) {
            copy[i] = heap[i];
        }

        int n = size;
        // move the max to the end, then fix the heap (n becomes smaller)
        for (int last = n - 1; last > 0; last--) {
            swap(copy, 0, last);
            heapifyDown(copy, last, 0);
        }

        // copy is now in increasing order, so print from the end
        System.out.println("Patients in priority order (highest first):");
        System.out.println("ID\tName\tPriority");
        for (int i = n - 1; i >= 0; i--) {
            copy[i].show();
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // given patients (inserted one by one in arrival order)
        insert(new Patient("P101", "Ali", 30));
        insert(new Patient("P102", "Ahmed", 50));
        insert(new Patient("P103", "Sara", 20));
        insert(new Patient("P104", "Hamza", 70));
        insert(new Patient("P105", "Ayesha", 40));
        insert(new Patient("P106", "Usman", 90));
        insert(new Patient("P107", "Fatima", 60));
        insert(new Patient("P108", "Hassan", 80));

        int choice;
        do {
            System.out.println("\n===== Hospital Emergency System =====");
            System.out.println("1. Insert new patient");
            System.out.println("2. Treat highest priority patient");
            System.out.println("3. Show highest priority patient");
            System.out.println("4. Display all patients (heap order)");
            System.out.println("5. Heap Sort (priority order)");
            System.out.println("6. Run test (treat 2, insert P109, heap sort)");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter ID: ");
                String id = sc.next();
                System.out.print("Enter name: ");
                String name = sc.next();
                System.out.print("Enter priority: ");
                int pr = sc.nextInt();
                insert(new Patient(id, name, pr));
            } else if (choice == 2) {
                treatPatient();
            } else if (choice == 3) {
                peek();
            } else if (choice == 4) {
                display();
            } else if (choice == 5) {
                heapSort();
            } else if (choice == 6) {
                treatPatient();
                treatPatient();
                insert(new Patient("P109", "Zain", 85));
                System.out.println("\nHeap after test:");
                display();
                System.out.println();
                heapSort();
            } else if (choice != 0) {
                System.out.println("Invalid choice!");
            }
        } while (choice != 0);

        System.out.println("Program ended.");
    }
}