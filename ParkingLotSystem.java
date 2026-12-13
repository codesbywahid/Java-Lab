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