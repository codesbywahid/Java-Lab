import java.util.Scanner;
public class ParkingLotSystem {
    
    static class Car {
        String plate, owner;
        boolean vip;
        int hours, slot;

        Car(String plate, String owner, boolean vip, int hours) {
            this.plate = plate;
            this.owner = owner;
            this.vip = vip;
            this.hours = hours;
            this.slot = -1;
        }

        // lower value = higher priority
        int priority() {
            if (vip) return 0;
            return 100 - hours;
        }
    }
    //  Linked list for parked cars 
    static class Node {
        Car car;
        Node next;
        Node(Car car) { this.car = car; this.next = null; }
    }

    static class SlotList {
        Node head;
        int size;

        SlotList() { head = null; size = 0; }

        void add(Car c) {
            Node n = new Node(c);
            n.next = head;
            head = n;
            size++;
        }

        boolean remove(String plate) {
            if (head == null) return false;
            if (head.car.plate.equals(plate)) {
                head = head.next; size--; return true;
            }
            Node cur = head;
            while (cur.next != null) {
                if (cur.next.car.plate.equals(plate)) {
                    cur.next = cur.next.next;
                    size--;
                    return true;
                }
                cur = cur.next;
            }
            return false;
        }

        Car[] toArray() {
            Car[] arr = new Car[size];
            Node cur = head;
            int i = 0;
            while (cur != null) { arr[i++] = cur.car; cur = cur.next; }
            return arr;
        }

        int size() { return size; }
    }
    // Hash table for search 
    static class HashTable {
        String[] keys;
        Car[] values;
        int capacity;

        HashTable(int capacity) {
            this.capacity = capacity;
            keys = new String[capacity];
            values = new Car[capacity];
        }

        int hash(String s) {
            int h = 0;
            for (int i = 0; i < s.length(); i++) h = (h * 31 + s.charAt(i)) % capacity;
            if (h < 0) h += capacity;
            return h;
        }

        void put(String plate, Car car) {
            int idx = hash(plate);
            int start = idx;
            while (keys[idx] != null && !keys[idx].equals(plate)) {
                idx = (idx + 1) % capacity;
                if (idx == start) return;
            }
            keys[idx] = plate;
            values[idx] = car;
        }

        Car get(String plate) {
            int idx = hash(plate);
            int start = idx;
            while (keys[idx] != null) {
                if (keys[idx].equals(plate)) return values[idx];
                idx = (idx + 1) % capacity;
                if (idx == start) break;
            }
            return null;
        }

        boolean remove(String plate) {
            int idx = hash(plate);
            int start = idx;
            while (keys[idx] != null) {
                if (keys[idx].equals(plate)) {
                    keys[idx] = null;
                    values[idx] = null;
                    rehashFrom(idx);
                    return true;
                }
                idx = (idx + 1) % capacity;
                if (idx == start) break;
            }
            return false;
        }

        void rehashFrom(int hole) {
            int idx = (hole + 1) % capacity;
            while (keys[idx] != null) {
                String k = keys[idx];
                Car v = values[idx];
                keys[idx] = null;
                values[idx] = null;
                put(k, v);
                idx = (idx + 1) % capacity;
            }
}}
 // Stack (lane / undo / redo) 
    static class CarStack {
        Car[] data;
        int top;

        CarStack(int capacity) { data = new Car[capacity]; top = -1; }

        void push(Car c) { if (top < data.length - 1) data[++top] = c; }
        Car pop() { return top < 0 ? null : data[top--]; }
        boolean isEmpty() { return top < 0; }
    }
    //  Queue (waiting list) 
    static class CarQueue {
        Car[] data;
        int front, rear, size;

        CarQueue(int capacity) {
            data = new Car[capacity];
            front = 0; rear = -1; size = 0;
        }

        void enqueue(Car c) {
            if (size == data.length) return;
            rear = (rear + 1) % data.length;
            data[rear] = c;
            size++;
        }

        Car dequeue() {
            if (size == 0) return null;
            Car c = data[front];
            front = (front + 1) % data.length;
            size--;
            return c;
        }

        Car peek() { return size == 0 ? null : data[front]; }
        boolean isEmpty() { return size == 0; }
        int size() { return size; }
    }
    // Min-heap 
    static class PriorityHeap {
        Car[] heap;
        int size;

        PriorityHeap(int capacity) { heap = new Car[capacity]; size = 0; }

        void swap(int i, int j) {
            Car t = heap[i]; heap[i] = heap[j]; heap[j] = t;
        }

        void insert(Car c) {
            if (size == heap.length) return;
            heap[size] = c;
            int i = size;
            size++;
            while (i > 0) {
                int parent = (i - 1) / 2;
                if (heap[i].priority() < heap[parent].priority()) {
                    swap(i, parent);
                    i = parent;
                } else break;
            }
        }
        Car extractMin() {
            if (size == 0) return null;
            Car top = heap[0];
            heap[0] = heap[--size];
            heap[size] = null;
            int i = 0;
            while (true) {
                int l = 2 * i + 1, r = 2 * i + 2, smallest = i;
                if (l < size && heap[l].priority() < heap[smallest].priority()) smallest = l;
                if (r < size && heap[r].priority() < heap[smallest].priority()) smallest = r;
                if (smallest == i) break;
                swap(i, smallest);
                i = smallest;
            }
            return top;
        }

        boolean isEmpty() { return size == 0; }
    }