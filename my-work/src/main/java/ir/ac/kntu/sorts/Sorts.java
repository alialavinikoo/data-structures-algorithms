package ir.ac.kntu.sorts;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Sorts {

    public static void main(String[] args) {
        Sorts sorts = new Sorts();

        int[] arr = {64, 25, 12, 2444, 22, 11, 10, 23, 11, 132, 43, 1};
        int n = arr.length;
        System.out.print("Original array: ");
        sorts.printArray(arr);

        sorts.quickSort(arr, 0, n - 1);
        System.out.print("Sorted array: ");
        sorts.printArray(arr);
    }

    private void printArray(int[] arr) {
        for (int val : arr) {
            System.out.print(val + " ");
        }
        System.out.println();
    }

    private void swap(int[] arr, int i, int j) {
        int temp = arr[i];
        arr[i] = arr[j];
        arr[j] = temp;
    }

    //setting maximums on the right
    private void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    swap(arr, j + 1, j);
                }
            }
        }
    }

    //setting minimums on the left
    private void selectionSort(int[] arr) {
        int n = arr.length;

        for (int i = 0; i < n - 1; i++) {
            int pos = i;
            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[pos]) {
                    pos = j;
                }
            }
            swap(arr, i, pos);
        }
    }

    //inserting to the sorted part on the left
    private void insertionSort(int[] arr) {
        int n = arr.length;

        for (int i = 1; i < n; i++) {
            int x = arr[i];

            int j = i - 1;
            while (j <= 0 && arr[j] > x) {
                arr[j + 1] = arr[j];
                j--;
            }
            arr[j + 1] = x;
        }
    }

    private static int medianOfMedians(int[] arr, int low, int high) {
        int n = high - low + 1;
        if (n <= 5) {
            Arrays.sort(arr, low, high + 1);
            return low + n / 2;
        }

        int numGroups = (n + 4) / 5;
        int[] medians = new int[numGroups];

        for (int i = 0; i < numGroups; i++) {
            int start = low + i * 5;
            int end = Math.min(start + 4, high);
            Arrays.sort(arr, start, end + 1);
            medians[i] = arr[start + (end - start) / 2];
        }

        return medianOfMedians(medians, 0, numGroups - 1);
    }

    private int hoarePartition(int[] arr, int low, int high) {
        int pivot = arr[low];
        int i = low - 1;
        int j = high + 1;

        while (true) {
            do {
                i++;
            } while (arr[i] < pivot);

            do {
                j--;
            } while (arr[j] > pivot);

            if (i >= j) {
                return j;
            }

            swap(arr, i, j);
        }
    }   //faster

    private int lomutoPartition(int[] arr, int low, int high, int pivotIndex) {
        int pivot = arr[pivotIndex];
        int i = low - 1;

        for (int j = low; j < high; j++) {
            if (arr[j] < pivot) {
                i++;
                swap(arr, i, j);
            }
        }
        swap(arr, i + 1, high);
        return i + 1;
    }  //returns exact pivot index

    private void quickSort(int[] arr, int low, int high) {
        if (low < high) {

//            int pivot = hoarePartition(arr, low, high);
//            quickSort(arr, low, pivot);
//            quickSort(arr, pivot + 1, high);

//            int pivot = lomutoPartition(arr, low, high, high);
//            quickSort(arr, low, pivot - 1);
//            quickSort(arr, pivot + 1, high);

            int pivot = medianOfMedians(arr, low, high);
            pivot = lomutoPartition(arr, low, high, pivot);
            quickSort(arr, low, pivot - 1);
            quickSort(arr, pivot + 1, high);

        }
    }


    private void merge(int[] arr, int low, int m, int high) {
        int n1 = m - low + 1;
        int n2 = high - m;

        int[] a1 = new int[n1];
        int[] a2 = new int[n2];

        for (int i = 0; i < n1; i++) {
            a1[i] = arr[low + i];
        }

        for (int i = 0; i < n2; i++) {
            a2[i] = arr[m + 1 + i];
        }

        int i = 0;  //a1
        int j = 0;  //a2
        int k = low;    //arr

        while (i < n1 && j < n2) {
            if (a2[j] > a1[i]) {
                arr[k] = a1[i];
                i++;
            } else {
                arr[k] = a2[j];
                j++;
            }
            k++;
        }

        while (i < n1) {
            arr[k] = a1[i];
            i++;
            k++;
        }

        while (j < n2) {
            arr[k] = a2[j];
            j++;
            k++;
        }
    }

    private void mergeSort(int[] arr, int low, int high) {
        if (high > low) {
            int m = (low + high) / 2;

            mergeSort(arr, low, m);
            mergeSort(arr, m + 1, high);

            merge(arr, low, m, high);
        }
    }


    private int[] countingSort(int[] arr) {
        int n = arr.length;
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            max = Math.max(max, arr[i]);
        }

        int[] countArr = new int[max + 1];
        int[] outArr = new int[n];

        for (int i = 0; i < n; i++) {
            countArr[arr[i]]++;
        }

        for (int i = 1; i <= max; i++) {
            countArr[i] += countArr[i - 1];
        }

        for (int i = n - 1; i >= 0; i--) {
            outArr[countArr[arr[i]] - 1] = arr[i];
            countArr[arr[i]]--;
        }

        return outArr;
    }


    private int[] countingSortExp(int[] arr, int exp) {
        int n = arr.length;


        int[] countArr = new int[10];
        int[] outArr = new int[n];

        for (int i = 0; i < n; i++) {
            countArr[(arr[i] / exp) % 10]++;
        }

        for (int i = 1; i <= 9; i++) {
            countArr[i] += countArr[i - 1];
        }

        for (int i = n - 1; i >= 0; i--) {
            outArr[countArr[(arr[i] / exp) % 10] - 1] = arr[i];
            countArr[(arr[i] / exp) % 10]--;
        }

        return outArr;
    }

    private int[] radixSort(int[] arr) {
        int n = arr.length;
        int max = Integer.MIN_VALUE;

        for (int i = 0; i < n; i++) {
            max = Math.max(max, arr[i]);
        }

        for (int exp = 1; max / exp > 0; exp *= 10) {
            arr = countingSortExp(arr, exp);
        }
        return arr;
    }


    private void insertionSortList(List<Float> bucket) {
        int n = bucket.size();

        for (int i = 1; i < n; i++) {
            float x = bucket.get(i);

            int j = i - 1;
            while (j <= 0 && bucket.get(j) > x) {
                bucket.set(j + 1, bucket.get(j));
                j--;
            }
            bucket.set(j + 1, x);
        }
    }

    private void bucketSort(float[] arr) {
        int n = arr.length;

        // 1) Create n empty buckets
        List<Float>[] buckets = new ArrayList[n];
        for (int i = 0; i < n; i++) {
            buckets[i] = new ArrayList<>();
        }

        // 2) Put array elements in different buckets
        for (int i = 0; i < n; i++) {
            int bi = (int) (n * arr[i]);
            buckets[bi].add(arr[i]);
        }

        // 3) Sort individual buckets using insertion sort
        for (int i = 0; i < n; i++) {
            insertionSortList(buckets[i]);
        }

        // 4) Concatenate all buckets into arr[]
        int index = 0;
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < buckets[i].size(); j++) {
                arr[index++] = buckets[i].get(j);
            }
        }
    }


    private int getNextGap(int gap) {
        // Shrink gap by Shrink factor
        gap = (gap * 10) / 13;
        return Math.max(gap, 1);
    }

    private void combSort(int[] arr) {
        int n = arr.length;

        int gap = n;
        boolean swapped = true;
        // Keep running while gap is more than 1 or last iteration caused a swap
        while (gap != 1 || swapped) {
            gap = getNextGap(gap);

            swapped = false;

            for (int i = 0; i < n - gap; i++) {
                if (arr[i] > arr[i + gap]) {
                    swap(arr, i, i + gap);
                    swapped = true;
                }
            }
        }
    }


    private int shellSort(int[] arr) {
        int n = arr.length;

        // Start with a big gap, then reduce the gap
        for (int gap = n / 2; gap > 0; gap /= 2) {
            // Do a gapped insertion sort for this gap size.
            // The first gap elements a[0..gap-1] are already
            // in gapped order keep adding one more element
            // until the entire array is gap sorted
            for (int i = gap; i < n; i++) {
                // add a[i] to the elements that have been gap
                // sorted save a[i] in temp and make a hole at
                // position i
                int temp = arr[i];

                // shift earlier gap-sorted elements up until
                // the correct location for a[i] is found
                int j = i;
                while (j >= gap && arr[j - gap] > temp) {
                    arr[j] = arr[j - gap];
                    j -= gap;
                }

                // put temp (the original a[i]) in its correct
                // location
                arr[j] = temp;
            }
        }
        return 0;
    }


    private void heapify(int[] arr, int heapSize, int index) {
        // Initialize largest as root
        int largest = index;
        // left index
        int left = 2 * index + 1;
        // right index
        int right = 2 * index + 2;
        // If left child is larger than root
        if (left < heapSize && arr[left] > arr[largest]) {
            largest = left;
        }

        // If right child is larger than largest so far
        if (right < heapSize && arr[right] > arr[largest]) {
            largest = right;
        }

        // If largest is not root
        if (largest != index) {
            swap(arr, largest, index);

            // Recursively heapify the affected sub-tree
            heapify(arr, heapSize, largest);
        }
    }

    private void heapSort(int[] arr) {
        int n = arr.length;

        // Build heap
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(arr, n, i);
        }

        // One by one extract an element from heap
        for (int i = n - 1; i > 0; i--) {

            // Move current root to end
            swap(arr, 0, i);

            // Call max heapify on the reduced heap
            heapify(arr, i, 0);
        }
    }


}
