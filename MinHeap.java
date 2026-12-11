public class MinHeap {
    static int[] heap = new int[100];
    static int size = 0;

    public static void insert(int value) {
        if (size == heap.length) {
            System.out.println("Heap is full!");
            return;
        }

        heap[size] = value;
        heapifyUp(size);
        size++;
    }

    public static void heapifyUp(int index) {
        int parent = (index - 1) / 2;

        while (index > 0 && heap[index] < heap[parent]) {
            int temp = heap[index];
            heap[index] = heap[parent];
            heap[parent] = temp;

            index = parent;
            parent = (index - 1) / 2;
        }
    }

    public static int deleteMin() {                          
        if (size == 0) {
            System.out.println("Heap is empty!");
            return -1;
        }

        int min = heap[0];                                   
        heap[0] = heap[size - 1];
        size--;

        heapifyDown(0);

        return min;
    }

    public static void heapifyDown(int index) {
        while (true) {
            int left = 2 * index + 1;
            int right = 2 * index + 2;
            int smallest = index;

            if (left < size && heap[left] < heap[smallest]) {   
                smallest = left;
            }

            if (right < size && heap[right] < heap[smallest]) { 
                smallest = right;
            }

            if (smallest == index) {
                break;
            }

            int temp = heap[index];
            heap[index] = heap[smallest];
            heap[smallest] = temp;

            index = smallest;
        }
    }

    public static void heapSort() {
        int originalSize = size;

        for (int i = size - 1; i > 0; i--) {
            int temp = heap[0];
            heap[0] = heap[i];
            heap[i] = temp;

            size--;
            heapifyDown(0);
        }

        size = originalSize;
    }

    public static void main(String[] args) {
        insert(40);
        insert(10);
        insert(30);
        insert(50);
        insert(60);

        System.out.println("Min removed: " + deleteMin());

        heapSort();

        System.out.println("Sorted array (descending, since min-heap sort):");
        for (int i = 0; i < size; i++) {
            System.out.print(heap[i] + " ");
        }
    }
}