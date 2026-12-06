import java.util.Collections;
import java.util.LinkedList;

public class main {

    static ListNode build(int... values) {
        ListNode dummy = new ListNode();
        ListNode tail = dummy;
        for (int v : values) {
            tail.next = new ListNode(v);
            tail = tail.next;
        }
        return dummy.next;
    }

    static String toString(ListNode head) {
        StringBuilder sb = new StringBuilder("[");
        while (head != null) {
            sb.append(head.val);
            if (head.next != null) {
                sb.append(",");
            }
            head = head.next;
        }
        return sb.append("]").toString();
    }

    // 7 завдання
    static LinkedList<Integer> mergeWithCollections(LinkedList<Integer> list1, LinkedList<Integer> list2) {
        LinkedList<Integer> result = new LinkedList<>(list1);
        result.addAll(list2);
        Collections.sort(result);
        return result;
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        // Example 1
        ListNode a1 = build(1, 2, 4);
        ListNode b1 = build(1, 3, 4);
        System.out.println("Example 1: list1 = " + toString(a1) + ", list2 = " + toString(b1));
        System.out.println("Output: " + toString(solution.mergeTwoLists(a1, b1)));

        // Example 2
        ListNode a2 = build();
        ListNode b2 = build();
        System.out.println("Example 2: list1 = " + toString(a2) + ", list2 = " + toString(b2));
        System.out.println("Output: " + toString(solution.mergeTwoLists(a2, b2)));

        // Example 3
        ListNode a3 = build();
        ListNode b3 = build(0);
        System.out.println("Example 3: list1 = " + toString(a3) + ", list2 = " + toString(b3));
        System.out.println("Output: " + toString(solution.mergeTwoLists(a3, b3)));

        System.out.println();

        // Example 1
        LinkedList<Integer> c1 = new LinkedList<>(java.util.List.of(1, 2, 4));
        LinkedList<Integer> d1 = new LinkedList<>(java.util.List.of(1, 3, 4));
        System.out.println("Example 1: list1 = " + c1 + ", list2 = " + d1);
        System.out.println("Output: " + mergeWithCollections(c1, d1));

        // Example 2
        LinkedList<Integer> c2 = new LinkedList<>();
        LinkedList<Integer> d2 = new LinkedList<>();
        System.out.println("Example 2: list1 = " + c2 + ", list2 = " + d2);
        System.out.println("Output: " + mergeWithCollections(c2, d2));

        // Example 3
        LinkedList<Integer> c3 = new LinkedList<>();
        LinkedList<Integer> d3 = new LinkedList<>(java.util.List.of(0));
        System.out.println("Example 3: list1 = " + c3 + ", list2 = " + d3);
        System.out.println("Output: " + mergeWithCollections(c3, d3));
    }
}