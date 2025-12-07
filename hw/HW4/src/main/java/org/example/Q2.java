package org.example;

import java.util.*;

public class Q2 {

    public static int findMinCost(List<Integer> numbers) {
        PriorityQueue<Integer> pq = new PriorityQueue<>(numbers);
        int totalCost = 0;

        while (pq.size() > 1) {
            int first = pq.poll();
            int second = pq.poll();
            int sum = first + second;
            totalCost += sum;
            pq.offer(sum);
        }

        return totalCost;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("enter n: ");
        int n = scanner.nextInt();

        List<Integer> numbers = new ArrayList<>();
        System.out.println("enter numbers:");
        for (int i = 0; i < n; i++) {
            numbers.add(scanner.nextInt());
        }

        int result = findMinCost(numbers);
        System.out.println("minimum cost: " + result);
    }
}

