package ir.ac.kntu.stack;

public class ArrayStack {
    private int maxSize;
    private int top = 0;
    private int[] array;

    public ArrayStack(int maxSize) {
        this.maxSize = maxSize;
        array = new int[maxSize];
    }

    private boolean isEmpty() {
        return top == 0;
    }

    private void push(int data) {
        if (top < maxSize) {
            array[top] = data;
            top++;
        }
    }

    private int top() {
        if (top > 0) {
            return array[top - 1];
        }
        return -1;
    }

    private int pop() {
        if (top > 0) {
            top--;
            int temp = array[top];
            array[top] = 0;
            return temp;
        }
        return -1;
    }
}
