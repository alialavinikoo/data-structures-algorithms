package org.example;

import java.util.*;

public class Q1 {

    public static int findMinPlatforms(List<Train> trains) {
        trains.sort(Comparator
                .comparingInt((Train t) -> t.arrival)
                .thenComparingInt(t -> t.departure));

        PriorityQueue<Integer> platformQueue = new PriorityQueue<>();

        for (Train train : trains) {
            if (!platformQueue.isEmpty() && train.arrival >= platformQueue.peek()) {
                platformQueue.poll();
            }
            platformQueue.offer(train.departure);
        }

        return platformQueue.size();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter number of trains: ");
        int n = scanner.nextInt();

        List<Train> trains = new ArrayList<>();
        System.out.println("Enter train times:");
        for (int i = 0; i < n; i++) {
            int arrival = scanner.nextInt();
            int departure = scanner.nextInt();
            trains.add(new Train(arrival, departure));
        }

        int result = findMinPlatforms(trains);
        System.out.println("Minimum platforms: " + result);
    }
}

class Train {
    int arrival;
    int departure;

    public Train(int arrival, int departure) {
        this.arrival = arrival;
        this.departure = departure;
    }
}
