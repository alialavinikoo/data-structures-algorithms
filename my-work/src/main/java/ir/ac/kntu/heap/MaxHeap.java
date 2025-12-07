package ir.ac.kntu.heap;

public class MaxHeap {

    private int capacity;
    private int size = 0;
    private int[] heapArray;

    public MaxHeap(int n) {
        capacity = n;
        heapArray = new int[capacity];
        size = 0;
    }

    private void swap(int[] arr, int a, int b) {
        int temp = arr[a];
        arr[a] = arr[b];
        arr[b] = temp;
    }

    private int right(int i) {
        return i * 2 + 2;
    }

    private int left(int i) {
        return i * 2 + 1;
    }

    private int parent(int i) {
        return (i - 1) / 2;
    }

    public boolean insert(int key) {
        if (size == capacity) {
            return false;
        }
        heapArray[size] = key;
        size++;

        int i = size - 1;
        while (i != 0 && heapArray[i] > heapArray[parent(i)]) {
            swap(heapArray, i, parent(i));
            i = parent(i);
        }
        return true;
    }

}

