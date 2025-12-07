package org.example;

import java.util.Arrays;

public class Q2 {
    public static void main(String[] args) {
        int[] A = {10, 22, 9, 33, 21, 50, 41, 60};

        System.out.println(LIS(A, A.length));
    }

    private static int LIS(int[] A, int n) {
        int[] helper = new int[n];
        Arrays.fill(helper, 1);
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if(A[i] > A[j] && helper[i] < helper[j] + 1) {
                    helper[i] = helper[j] + 1;
                }
            }
            printArray(helper);
        }
        int max = 1;
        for (int i = 0; i < n; i++)
            max = Math.max(max, helper[i]);

        return max;
    }

    private static void printArray(int[] array) {
        for (int num : array) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}
