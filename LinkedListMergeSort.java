class ListNode {
    int val;
    ListNode next;
    ListNode(int val) { this.val = val; }
}

public class LinkedListMergeSort {

    // Main merge sort function
    public static ListNode mergeSort(ListNode head) {
        // Base case: 0 or 1 node
        if (head == null || head.next == null) {
            return head;
        }

        // Step 1: Middle find karo (slow-fast pointer)
        ListNode mid = getMiddle(head);
        ListNode rightHead = mid.next;
        mid.next = null;  // list ko 2 halves mein todo

        // Step 2: Dono halves recursively sort karo
        ListNode left = mergeSort(head);
        ListNode right = mergeSort(rightHead);

        // Step 3: Merge karo
        return merge(left, right);
    }

    // Slow-fast pointer se middle find karo
    private static ListNode getMiddle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head.next;

        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }
        return slow;
    }

    // Do sorted lists ko merge karo
    private static ListNode merge(ListNode a, ListNode b) {
        ListNode dummy = new ListNode(0);
        ListNode tail = dummy;

        while (a != null && b != null) {
            if (a.val <= b.val) {
                tail.next = a;
                a = a.next;
            } else {
                tail.next = b;
                b = b.next;
            }
            tail = tail.next;
        }

        // Bacha hua attach karo
        tail.next = (a != null) ? a : b;

        return dummy.next;
    }

    // Helper: list print karo
    public static void printList(ListNode head) {
        while (head != null) {
            System.out.print(head.val + " ");
            head = head.next;
        }
        System.out.println();
    }

    // Helper: array se list banao
    public static ListNode createList(int[] arr) {
        if (arr.length == 0) return null;
        ListNode head = new ListNode(arr[0]);
        ListNode curr = head;
        for (int i = 1; i < arr.length; i++) {
            curr.next = new ListNode(arr[i]);
            curr = curr.next;
        }
        return head;
    }

    public static void main(String[] args) {
        int[] arr = {4, 2, 1, 3, 5, 0};
        ListNode head = createList(arr);

        System.out.print("Original: ");
        printList(head);

        head = mergeSort(head);

        System.out.print("Sorted:   ");
        printList(head);
    }
}