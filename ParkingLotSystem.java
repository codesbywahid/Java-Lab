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

        int priority() {
            if (vip) return 0;
            return 100 - hours;
        }
    }

    static class Node {
        Car car;
        Node next;
        Node(Car car) { this.car = car; this.next = null; }
    }

    static class SlotList {
        Node head;
        int size;

        SlotList() { head = null; size = 0; }

        void linkedListAdd(Car c) {
            Node n = new Node(c);
            n.next = head;
            head = n;
            size++;
        }

        boolean linkedListRemove(String plate) {
            if (head == null) return false;
            if (head.car.plate.equals(plate)) {
                head = head.next; size--; 
                return true;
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

        Car[] linkedListToArray() {
            Car[] arr = new Car[size];
            Node cur = head;
            int i = 0;
            while (cur != null) { arr[i++] = cur.car; cur = cur.next; }
            return arr;
        }

        int linkedListSize() 
        { return size; }
    }

    static class HashTable {
        String[] keys;
        Car[] values;
        int capacity;

        HashTable(int capacity) {
            this.capacity = capacity;
            keys = new String[capacity];
            values = new Car[capacity];
        }

        int hashFunction(String s) {
            int h = 0;
            for (int i = 0; i < s.length(); i++) h = (h * 31 + s.charAt(i)) % capacity;
            if (h < 0) h += capacity;
            return h;
        }

        void hashPut(String plate, Car car) {
            int idx = hashFunction(plate);
            int start = idx;
            while (keys[idx] != null && !keys[idx].equals(plate)) {
                idx = (idx + 1) % capacity;
                if (idx == start) return;
            }
            keys[idx] = plate;
            values[idx] = car;
        }

        Car hashGet(String plate) {
            int idx = hashFunction(plate);
            int start = idx;
            while (keys[idx] != null) {
                if (keys[idx].equals(plate)) return values[idx];
                idx = (idx + 1) % capacity;
                if (idx == start) break;
            }
            return null;
        }

        boolean hashRemove(String plate) {
            int idx = hashFunction(plate);
            int start = idx;
            while (keys[idx] != null) {
                if (keys[idx].equals(plate)) {
                    keys[idx] = null;
                    values[idx] = null;
                    hashRehashFrom(idx);
                    return true;
                }
                idx = (idx + 1) % capacity;
                if (idx == start) break;
            }
            return false;
        }

        void hashRehashFrom(int hole) {
            int idx = (hole + 1) % capacity;
            while (keys[idx] != null) {
                String k = keys[idx];
                Car v = values[idx];
                keys[idx] = null;
                values[idx] = null;
                hashPut(k, v);
                idx = (idx + 1) % capacity;
            }
        }
    }

    static class CarStack {
        Car[] data;
        int top;

        CarStack(int capacity) { data = new Car[capacity]; top = -1; }

        void stackPush(Car c) { if (top < data.length - 1) data[++top] = c; }

        void stackPushBack(Car c) {
            if (top >= data.length - 1) return;
            for (int i = top; i >= 0; i--) data[i + 1] = data[i];
            data[0] = c;
            top++;
        }

        Car stackPop() { return top < 0 ? null : data[top--]; }

        Car stackPopBack() {
            if (top < 0) return null;
            Car c = data[0];
            for (int i = 1; i <= top; i++) data[i - 1] = data[i];
            data[top] = null;
            top--;
            return c;
        }

        Car stackPeekBack() { return top < 0 ? null : data[0]; }

        boolean stackIsEmpty() { return top < 0; }

        int stackSize() { return top + 1; }
    }

    static class CarQueue {
        Car[] data;
        int front, rear, size;

        CarQueue(int capacity) {
            data = new Car[capacity];
            front = 0; rear = -1; size = 0;
        }

        void queueEnqueue(Car c) {
            if (size == data.length) return;
            rear = (rear + 1) % data.length;
            data[rear] = c;
            size++;
        }

        Car queueDequeue() {
            if (size == 0) return null;
            Car c = data[front];
            front = (front + 1) % data.length;
            size--;
            return c;
        }

        Car queuePeek() { return size == 0 ? null : data[front]; }
        boolean queueIsEmpty() { return size == 0; }
        int queueSize() { return size; }
    }

    static class PriorityHeap {
        Car[] heap;
        int size;

        PriorityHeap(int capacity) { heap = new Car[capacity]; size = 0; }

        void heapSwap(int i, int j) {
            Car t = heap[i]; heap[i] = heap[j]; heap[j] = t;
        }

        void heapInsert(Car c) {
            if (size == heap.length) return;
            heap[size] = c;
            int i = size;
            size++;
            while (i > 0) {
                int parent = (i - 1) / 2;
                if (heap[i].priority() < heap[parent].priority()) {
                    heapSwap(i, parent);
                    i = parent;
                } else break;
            }
        }

        Car heapExtractMin() {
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
                heapSwap(i, smallest);
                i = smallest;
            }
            return top;
        }

        boolean heapIsEmpty() { return size == 0; }
    }

    static void insertionSortByPlate(Car[] arr) {
        for (int i = 1; i < arr.length; i++) {
            Car key = arr[i];
            int j = i - 1;
            while (j >= 0 && arr[j].plate.compareTo(key.plate) > 0) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = key;
        }
    }

    static class ParkingLot {
        SlotList parked;
        HashTable lookup;
        CarStack lane, undoStack, redoStack;
        CarQueue waiting;
        PriorityHeap priority;
        int totalSlots, nextSlot;

        ParkingLot(int totalSlots) {
            this.totalSlots = totalSlots;
            parked    = new SlotList();
            lookup    = new HashTable(totalSlots * 2 + 7);
            lane      = new CarStack(totalSlots);
            undoStack = new CarStack(200);
            redoStack = new CarStack(200);
            waiting   = new CarQueue(100);
            priority  = new PriorityHeap(totalSlots + 100);
            nextSlot  = 1;
        }

        void park(Car c, boolean record) {
            if (parked.linkedListSize() >= totalSlots) {
                waiting.queueEnqueue(c);
                System.out.println("Lot full -> " + c.plate + " added to waiting queue.");
                return;
            }
            c.slot = nextSlot++;
            parked.linkedListAdd(c);
            lookup.hashPut(c.plate, c);
            lane.stackPush(c);
            priority.heapInsert(c);
            if (record) {
                undoStack.stackPush(c);
                clearRedo();
            }
            System.out.println("Parked " + c.plate + " at slot " + c.slot);
        }

        void parkAtBack(Car c) {
            if (parked.linkedListSize() >= totalSlots) {
                waiting.queueEnqueue(c);
                System.out.println("Lot full -> " + c.plate + " added to waiting queue.");
                return;
            }
            c.slot = nextSlot++;
            parked.linkedListAdd(c);
            lookup.hashPut(c.plate, c);
            lane.stackPushBack(c);
            priority.heapInsert(c);
            System.out.println("Parked " + c.plate + " at slot " + c.slot + " (back)");
        }

        Car search(String plate) {
            return lookup.hashGet(plate);
        }

        boolean remove(String plate, boolean record) {
            Car c = lookup.hashGet(plate);
            if (c == null) return false;
            lookup.hashRemove(plate);
            parked.linkedListRemove(plate);
            rebuildLane();
            if (record) {
                undoStack.stackPush(c);
                clearRedo();
            }
            Car next = waiting.queueDequeue();
            if (next != null) {
                System.out.println("Pulling " + next.plate + " from waiting queue.");
                park(next, false);
            }
            return true;
        }

        Car removeFromBack() {
            Car c = lane.stackPopBack();
            if (c == null) return null;
            lookup.hashRemove(c.plate);
            parked.linkedListRemove(c.plate);
            return c;
        }

        void rebuildLane() {
            Car[] all = parked.linkedListToArray();
            lane = new CarStack(totalSlots);
            for (int i = all.length - 1; i >= 0; i--) lane.stackPush(all[i]);
        }

        void displaySorted() {
            Car[] arr = parked.linkedListToArray();
            insertionSortByPlate(arr);
            System.out.println("Plate      Owner              Slot  Hours VIP");
            for (int i = 0; i < arr.length; i++) {
                Car c = arr[i];
                System.out.println(c.plate + "   " + c.owner + "   " + c.slot + "   " + c.hours + "   " + (c.vip ? "YES" : "no"));
            }
        }

        void report() {
            int occupied = parked.linkedListSize();
            int free = totalSlots - occupied;
            int vipCount = 0;
            long revenue = 0;
            Car[] arr = parked.linkedListToArray();
            for (int i = 0; i < arr.length; i++) {
                if (arr[i].vip) vipCount++;
                revenue += arr[i].hours * 50L;
            }
            System.out.println("Total slots: " + totalSlots);
            System.out.println("Occupied: " + occupied);
            System.out.println("Free: " + free);
            System.out.println("VIP parked: " + vipCount);
            System.out.println("Waiting: " + waiting.queueSize());
            System.out.println("Revenue: Rs. " + revenue);
        }

        void processPriority() {
            System.out.println("Priority service:");
            int served = 0;
            while (!priority.heapIsEmpty()) {
                Car c = priority.heapExtractMin();
                if (lookup.hashGet(c.plate) != null) {
                    System.out.println("Serving " + c.plate + " (VIP=" + c.vip + ", hours=" + c.hours + ")");
                    served++;
                    if (served >= 5) break;
                }
            }
            if (served == 0) System.out.println("No priority cars.");
        }

        void undo() {
            Car c = undoStack.stackPop();
            if (c == null) { System.out.println("Nothing to undo."); return; }
            if (lookup.hashGet(c.plate) != null) {
                remove(c.plate, false);
                redoStack.stackPush(c);
                System.out.println("Undo: removed " + c.plate);
            } else {
                park(c, false);
                redoStack.stackPush(c);
                System.out.println("Undo: re-parked " + c.plate);
            }
        }

        void redo() {
            Car c = redoStack.stackPop();
            if (c == null) { System.out.println("Nothing to redo."); return; }
            if (lookup.hashGet(c.plate) == null) {
                park(c, false);
                undoStack.stackPush(c);
                System.out.println("Redo: re-parked " + c.plate);
            } else {
                remove(c.plate, false);
                undoStack.stackPush(c);
                System.out.println("Redo: removed " + c.plate);
            }
        }

        void clearRedo() { while (!redoStack.stackIsEmpty()) redoStack.stackPop(); }

        void showWaiting() {
            System.out.println("Waiting queue size: " + waiting.queueSize());
            if (!waiting.queueIsEmpty()) System.out.println("Next: " + waiting.queuePeek().plate);
        }
    }

    public static void main(String[] args) {
        ParkingLot lot = new ParkingLot(20);

        lot.park(new Car("ABC-101", "Abdul Wahid", true,  5), false);
        lot.park(new Car("ABC-102", "Suffiyan",    false, 2), false);
        lot.park(new Car("ABC-103", "Ibrahim",     false, 7), false);
        lot.park(new Car("XYZ-201", "Ali",         true,  1), false);
        lot.park(new Car("XYZ-202", "Hamza",       false, 3), false);
        lot.park(new Car("XYZ-203", "Bilal",       false, 9), false);
        lot.park(new Car("LMN-301", "Usman",       true,  4), false);
        lot.park(new Car("LMN-302", "Talha",       false, 6), false);
        lot.park(new Car("LMN-303", "Zain",        false, 2), false);
        lot.park(new Car("QRS-401", "Ahmed",       true, 10), false);
        lot.park(new Car("QRS-402", "Fahad",       false, 1), false);
        lot.park(new Car("QRS-403", "Saad",        false, 8), false);
        lot.park(new Car("TUV-501", "Kashif",      true,  3), false);
        lot.park(new Car("TUV-502", "Noman",       false, 5), false);
        lot.park(new Car("TUV-503", "Imran",       false, 7), false);
        lot.park(new Car("WXY-601", "Rehan",       false, 2), false);
        lot.park(new Car("WXY-602", "Danish",      false, 4), false);
        lot.park(new Car("WXY-603", "Salman",      true,  6), false);
        lot.park(new Car("ZAB-701", "Tariq",       false, 3), false);
        lot.park(new Car("ZAB-702", "Adnan",       false, 1), false);
        lot.park(new Car("ZAB-703", "Waleed",      false, 2), false);
        lot.park(new Car("CDE-801", "Yasir",       true,  4), false);
        lot.park(new Car("CDE-802", "Junaid",      false, 6), false);
        lot.park(new Car("CDE-803", "Shahid",      false, 3), false);
        lot.park(new Car("FGH-901", "Arif",        false, 5), false);

        System.out.println("\n" + lot.parked.linkedListSize() + " parked, 5 waiting.\n");

        Scanner in = new Scanner(System.in);
        boolean running = true;

        while (running) {
            System.out.println("\n1. Park  2. Search  3. Remove  4. Display");
            System.out.println("5. Report  6. Priority  7. Undo  8. Redo  9. Waiting  0. Exit");
            System.out.println("10. Park at Back  11. Remove from Back  12. Peek Back");
            System.out.print("Choice: ");
            String ch = in.nextLine().trim();

            if (ch.equals("1")) {
                System.out.print("Plate: ");  String p = in.nextLine().trim();
                System.out.print("Owner: ");  String o = in.nextLine().trim();
                System.out.print("VIP (y/n): "); boolean v = in.nextLine().trim().equalsIgnoreCase("y");
                System.out.print("Hours: ");  int h = Integer.parseInt(in.nextLine().trim());
                lot.park(new Car(p, o, v, h), true);

            } else if (ch.equals("2")) {
                System.out.print("Plate: ");
                Car c = lot.search(in.nextLine().trim());
                if (c == null) System.out.println("Not found.");
                else System.out.println("Found: " + c.plate + " | " + c.owner + " | slot " + c.slot + " | VIP=" + c.vip + " | hours=" + c.hours);

            } else if (ch.equals("3")) {
                System.out.print("Plate: ");
                System.out.println(lot.remove(in.nextLine().trim(), true) ? "Removed." : "Not found.");

            } else if (ch.equals("4")) lot.displaySorted();
            else if (ch.equals("5")) lot.report();
            else if (ch.equals("6")) lot.processPriority();
            else if (ch.equals("7")) lot.undo();
            else if (ch.equals("8")) lot.redo();
            else if (ch.equals("9")) lot.showWaiting();

            else if (ch.equals("10")) {
                System.out.print("Plate: ");  String p = in.nextLine().trim();
                System.out.print("Owner: ");  String o = in.nextLine().trim();
                System.out.print("VIP (y/n): "); boolean v = in.nextLine().trim().equalsIgnoreCase("y");
                System.out.print("Hours: ");  int h = Integer.parseInt(in.nextLine().trim());
                lot.parkAtBack(new Car(p, o, v, h));

            } else if (ch.equals("11")) {
                Car c = lot.removeFromBack();
                if (c == null) System.out.println("Lane empty.");
                else System.out.println("Removed from back: " + c.plate);

            } else if (ch.equals("12")) {
                Car c = lot.lane.stackPeekBack();
                if (c == null) System.out.println("Lane empty.");
                else System.out.println("Back car: " + c.plate + " | " + c.owner);

            } else if (ch.equals("0")) running = false;
            else System.out.println("Invalid.");
        }
        System.out.println("Bye.");
    }
}
