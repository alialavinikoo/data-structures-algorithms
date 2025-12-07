package ir.ac.kntu.linkedList;

public class SinglyLinkedList {
    Node head;

    public SinglyLinkedList(Node head) {
        this.head = head;
    }

    public SinglyLinkedList() {
    }

    public static void main(String[] args) {
        SinglyLinkedList list = new SinglyLinkedList();
        list.insertLast(new Node(0));
        list.insertLast(new Node(1));
        list.insertLast(new Node(7));
        list.insert(new Node(5), 2);
        SinglyLinkedList list2 = new SinglyLinkedList();
        list2.insertLast(new Node(0));
        list2.insertLast(new Node(0));
        list2.insertLast(new Node(11));
        list2.insert(new Node(1), 2);
        list.print();
        list2.print();
    }

    private void print() {
        Node cur = head;
        while (cur != null) {
            System.out.print(cur.data + "->");
            cur = cur.next;
        }
        System.out.println("null");
    }

    private int length() {
        int count = 0;
        Node cur = head;
        while (cur != null) {
            count++;
            cur = cur.next;
        }
        return count;
    }

    private void insertFirst(Node newNode) {
        newNode.next = head;
        head = newNode;
    }

    private void insertLast(Node newNode) {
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

    private void insert(Node newNode, int pos) {
        Node pre = null;
        Node cur = head;
        if (pos > length()) {
            System.out.println("pos out of length");
            return;
        }
        if (pos == 0) {
            insertFirst(newNode);
        } else {
            for (int i = 0; i < pos; i++) {
                pre = cur;
                cur = cur.next;
            }
            pre.next = newNode;
            newNode.next = cur;
        }
    }

    private void deleteFirst() {
        if (head == null) {
            return;
        }
        head = head.next;
    }

    private void deleteLast() {
        Node cur = head;
        if (head == null) {
            return;
        }

        if (head.next == null) {
            deleteFirst();
            return;
        }

        while (cur.next.next != null) {
            cur = cur.next;
        }

        cur.next = null;

    }

    private void delete(int pos) {
        if (pos >= length()) {
            System.out.println("pos out of length");
            return;
        }

        if (pos == 0) {
            deleteFirst();
        } else {
            Node pre = null;
            Node cur = head;
            for (int i = 0; i < pos; i++) {
                pre = cur;
                cur = cur.next;
            }
            pre.next = cur.next;
            cur.next = null;
        }
    }

    private int find(int target) {
        Node cur = head;
        int pos = 0;
        while (cur.next != null) {
            if (cur.data == target) {
                return pos;
            }

            cur = cur.next;
            pos++;
        }
        return -1;
    }

    private void reverse() {
        if (head == null) {
            return;
        }
        Node pre = null;
        Node cur = head;
        Node next = head.next;
        while (next != null) {
            cur.next = pre;
            pre = cur;
            cur = next;
            next = next.next;
        }
        cur.next = pre;
        head = cur;
    }

    private boolean isLoop() {
        Node fast = head;
        Node slow = head;
        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;

            if (fast == slow) {
                return true;
            }
        }
        return false;
    }

    private Node startOfLoop() {
        Node fast = head;
        Node slow = head;
        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;

            if (fast == slow) {
                Node temp = head;
                while (slow != temp) {
                    temp = temp.next;
                    slow = slow.next;
                }
                return temp;
            }
        }
        return null;
    }

    private void removeLoop() {
        Node fast = head;
        Node slow = head;
        while (fast != null && fast.next != null) {
            fast = fast.next.next;
            slow = slow.next;

            if (fast == slow) {
                Node temp = head;
                while (slow.next != temp.next) {
                    temp = temp.next;
                    slow = slow.next;
                }
                slow.next = null;
            }
        }
    }

    private SinglyLinkedList merge(SinglyLinkedList list1, SinglyLinkedList list2) {
        Node dummy = new Node(0);
        Node ptr = dummy;
        Node ptr1 = list1.head;
        Node ptr2 = list2.head;
        while (ptr2 != null && ptr1 != null) {
            if (ptr1.data >= ptr2.data) {
                ptr.next = ptr2;
                ptr2 = ptr2.next;
            } else {
                ptr.next = ptr1;
                ptr1 = ptr1.next;
            }
            ptr = ptr.next;
        }
        if (ptr1 == null) {
            ptr.next = ptr2;
        } else {
            ptr.next = ptr1;
        }
        return new SinglyLinkedList(dummy.next);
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
