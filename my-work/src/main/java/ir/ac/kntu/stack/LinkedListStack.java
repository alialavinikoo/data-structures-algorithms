package ir.ac.kntu.stack;

import java.util.LinkedList;

public class LinkedListStack {
    LinkedList<Integer> linkedList = new LinkedList<>();

    private boolean isEmpty() {
        return linkedList.isEmpty();
    }

    private void push(int data) {
        linkedList.addLast(data);
    }

    private int top() {
        return linkedList.getLast();
    }

    private int pop() {
        return linkedList.removeLast();
    }
}
