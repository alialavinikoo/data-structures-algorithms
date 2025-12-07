package org.example;

import java.util.Arrays;
import java.util.Collections;
import java.util.PriorityQueue;
import java.util.Scanner;

public class Q3 {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = scanner.nextInt();
        int[] tasks = new int[n];

        System.out.println("Enter tasks:");
        for (int i = 0; i < n; i++) {
            tasks[i] = scanner.nextInt();
        }

        System.out.print("Enter k: ");
        int k = scanner.nextInt();

        System.out.print("Enter t: ");
        int t = scanner.nextInt();

        int result = findMinTime(tasks, k, t);
        System.out.println("Minimum time: " + result);
    }

    private static int findMinTime(int[] tasks, int k, int t) {
        int leastTime = Arrays.stream(tasks).max().getAsInt();
        int mostTime = getMostTime(tasks, k);

        while (leastTime < mostTime) {
            int mid = (mostTime + leastTime) / 2;
            if (checkMid(tasks, k, mid)) {
                mostTime = mid;
            } else {
                leastTime = mid + 1;
            }
        }

        return leastTime * t;
    }

    private static boolean checkMid(int[] tasks, int k, int mid) {
        int coreCount = 1;
        int oneCoreTime = 0;

        for (int task : tasks) {
            if (oneCoreTime + task > mid) {
                coreCount++;
                oneCoreTime = task;
                if (coreCount > k) {
                    return false;
                }
            } else {
                oneCoreTime += task;
            }
        }

        return true;
    }

    public static int getMostTime(int[] tasks, int k) {
        int plots = (tasks.length + k - 1) / k;

        PriorityQueue<Integer> maxHeap = buildMaxHeap(tasks);

        int mostTime = 0;
        for (int i = 0; i < plots; i++) {
            if (!maxHeap.isEmpty()) {
                mostTime += maxHeap.poll();
            }
        }

        return mostTime;
    }

    private static PriorityQueue<Integer> buildMaxHeap(int[] tasks) {
        PriorityQueue<Integer> maxHeap = new PriorityQueue<>(Collections.reverseOrder());
        for (int task : tasks) {
            maxHeap.offer(task);
        }
        return maxHeap;
    }
}
