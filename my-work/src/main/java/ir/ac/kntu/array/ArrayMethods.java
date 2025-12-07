package ir.ac.kntu.array;

import java.util.Arrays;

public class ArrayMethods<T> {

    public static void main(String[] args) {
        int[] ali = {1, 3, 2, 1, 10, 12, 3, 5};
        ArrayMethods<Integer> arrayMethods = new ArrayMethods<>();

        System.out.println(arrayMethods.getKthSmallest(4, ali, 0, ali.length - 1));


        int[] array = { 3, 4, 5, 6, 7, 8, 9, 3};
        int result = arrayMethods.binarySearch(array, 4, 0, array.length - 1);
        System.out.println(result);
    }

    public void swap(T[] arr, int i, int j) {
        T temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public void intSwap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    public int hoarePartition(int[] array, int low, int high) {
        int pivot = array[low];
        int i = low - 1;
        int j = high + 1;

        while (true) {
            do {
                i++;
            } while (array[i] < pivot);

            do {
                j--;
            } while (array[j] > pivot);

            if (i >= j) {
                return j;
            }

            intSwap(array, i, j);
        }
    }   //faster

    public int lomutoPartition(int[] array, int low, int high) {
        int pivot = array[high];
        int i = low;

        for (int j = low; j < high; j++) {
            if (array[j] <= pivot) {
                intSwap(array, i, j);
                i++;
            }
        }
        intSwap(array, i, high);
        return i;
    }  //returns exact pivot index

    public void quickSort(int[] array, int low, int high) {
        if (low < high) {

            int pi = hoarePartition(array, low, high);
            quickSort(array, low, pi);
            quickSort(array, pi + 1, high);

            //int pi = lomutoPartition(array, low, high);
            //quickSort(array, low, pi + 1);
            //quickSort(array, pi + 1, high);

        }
    }

    public int getKthSmallest(int k, int[] array, int startIndex, int endIndex) {
        if (k >= array.length) {
            throw new Error("K is too large!");
        }

        int pivotIndex = lomutoPartition(array, startIndex, endIndex);

        if ((pivotIndex + 1) > k) {
            return getKthSmallest(k, array, startIndex, pivotIndex - 1);
        } else if ((pivotIndex + 1) < k) {
            return getKthSmallest(k, array, pivotIndex + 1, endIndex);
        } else {
            return array[pivotIndex];
        }
    }

    public int binarySearch(int[] array, int x, int low, int high) {

        if (high >= low) {
            int mid = low + high / 2;

            if (x == array[mid])
                return mid;

            if (x > array[mid]) {
                return binarySearch(array, x, mid + 1, high);
            }

            return binarySearch(array, x, low, mid - 1);
        }
        return -1;
    }

    public void reverseArray(T[] array) {
        int start = 0;
        int end = array.length - 1;
        while (start < end) {
            swap(array, start, end);
            start++;
            end--;
        }
    }

    public void moveZeros(Integer[] array) {
        int cur = 0;
        for (int i = 0; i < array.length; i++) {
            if (array[i] != 0 && array[cur] == 0) {
                Integer temp = array[cur];
                array[cur] = array[i];
                array[i] = temp;
            }
            else if (array[cur] != 0) {
                cur++;
            }
        }
    }

}
