package ir.ac.kntu.linkedList;


public class DoublyLinkedList {

    private Node head;
    private Node tail;

    public DoublyLinkedList() {
        this.tail = null;
        this.head = null;
    }

    public static void main(String[] args) {
        DoublyLinkedList list = new DoublyLinkedList();
        list.insertLast(1);
        list.insertLast(3);
        list.insertFirst(0);
        list.insert(2, 2);
        list.delete(0);
        list.print();
    }

    private void print() {
        Node cur = head;
        System.out.print("null<->");
        while (cur != null) {
            System.out.print(cur.data + "<->");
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

    private void insertFirst(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            tail = newNode;
            head = newNode;
        } else {
            head.pre = newNode;
            newNode.next = head;
            head = newNode;
        }
    }

    private void insertLast(int data) {
        Node newNode = new Node(data);
        if (head == null) {
            head = newNode;
            tail = newNode;
        } else {
            tail.next = newNode;
            newNode.pre = tail;
            tail = newNode;
        }
    }

    private void insert(int data, int pos) {
        Node newNode = new Node(data);
        Node cur = head;
        if (pos > length()) {
            System.out.println("pos out of length");
            return;
        }
        if (pos == 0) {
            insertFirst(data);
        } else if (pos == length()){
            insertLast(data);
        } else {
            for (int i = 0; i < pos; i++) {
                cur = cur.next;
            }
            newNode.next = cur;
            newNode.pre = cur.pre;
            cur.pre.next = newNode;
            cur.pre = newNode;
        }
    }

    private void deleteFirst() {
        if (head == null) {
            return;
        }
        if (head == tail) {
            head = null;
            tail = null;
        } else {
            head.next.pre = null;
            head = head.next;
        }
    }

    private void deleteLast() {
        if (head == null) {
            return;
        }
        if (head == tail) {
            head = null;
            tail = null;
        } else {
            tail.pre.next = null;
            tail = tail.next;
        }
    }

    private void delete(int pos) {
        Node cur = head;
        if (pos >= length()) {
            System.out.println("pos out of length");
            return;
        }
        if (pos == 0) {
            deleteFirst();
        } else if (pos == length() - 1){
            deleteLast();
        } else {
            for (int i = 0; i < pos; i++) {
                cur = cur.next;
            }
            cur.next.pre = cur.pre;
            cur.pre.next = cur.next;
            cur.next = null;
            cur.pre = null;
        }
    }

    private static class Node {
        Node pre;
        Node next;
        int data;

        public Node(int data) {
            this.next = null;
            this.data = data;
            this.pre = null;
        }
    }
}
