package org.example;

import java.util.Scanner;

public class Q1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("enter n: ");
        int n = scanner.nextInt();

        int[] A = new int[n];

        System.out.println("enter " + n + " number:");
        for (int i = 0; i < n; i++) {
            A[i] = scanner.nextInt();
        }

        int[] subArray = subArrayMaker(A, n);
        System.out.println("result:");
        for (int num : subArray) {
            if (num == Integer.MAX_VALUE) {
                break;
            }
            System.out.print(num + " ");
        }
    }

    public static int[] subArrayMaker(int[] A, int n) {
        int[] yes = new int[n];
        int[] no = new int[n];
        yes[0] = A[0];
        for (int i = 1; i < n; i++) {
            yes[i] = no[i - 1] + A[i];
            no[i] = Math.max(yes[i - 1], no[i - 1]);
            System.out.print("yes:  ");
            printArray(yes);
            System.out.print("no:  ");
            printArray(no);
        }
        int[] subArray = new int[n];
        int j = 0;
        for (int i = n - 1; i >= 0; i--) {
            if (yes[i] > no[i]) {
                subArray[j] = A[i];
                j++;
                i--;
            }
        }
        subArray[j] = Integer.MAX_VALUE;
        return subArray;
    }

    private static void printArray(int[] array) {
        for (int num : array) {
            System.out.print(num + " ");
        }
        System.out.println();
    }
}
