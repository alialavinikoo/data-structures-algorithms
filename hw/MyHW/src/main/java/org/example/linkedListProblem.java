
import java.util.Scanner;

public class linkedListProblem {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        SinglyLinkedList list = new SinglyLinkedList();

        for (int i = 0; i < n; i++) {
            int data = scanner.nextInt();
            list.insertLast(new Node(data));
        }

        int result = list.calculateSum();
        System.out.println(result);
    }

}

class Node {
    public int data;
    public Node next;

    public Node(int data) {
        this.data = data;
        next = null;
    }

}

class SinglyLinkedList {
    Node head;

    public SinglyLinkedList(Node head) {
        this.head = head;
    }

    public SinglyLinkedList() {
    }

    public void insertLast(Node newNode) {
        if (head == null) {
            head = newNode;
            return;
        }
        Node cur = head;
        while (cur.next != null) {
            cur = cur.next;
        }
        cur.next = newNode;
    }

    public int calculateSum() {
        if (head == null || head.next == null) {
            return 0;
        }

        Node slow = head, fast = head;
        while (fast.next != null && fast.next.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        Node secondHalf = reverseAndReturn(slow.next);
        slow.next = null;

        Node first = head;
        Node second = secondHalf;
        int sum = 0;
        while (second != null) {
            if (first.data == second.data) {
                sum += first.data;
            }
            first = first.next;
            second = second.next;
        }

        return sum;
    }

    private Node reverseAndReturn(Node node) {
        Node prev = null;
        Node current = node;
        while (current != null) {
            Node nextNode = current.next;
            current.next = prev;
            prev = current;
            current = nextNode;
        }
        return prev;
    }
}
