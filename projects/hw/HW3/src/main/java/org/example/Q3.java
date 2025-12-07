package org.example;

import java.util.Scanner;

public class Q3 {

    static int n;
    static int m;
    static boolean[][] safeBlocks;
    static Double[][][] dp;

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("enter n: ");
        n = scanner.nextInt();

        System.out.print("enter m: ");
        m = scanner.nextInt();

        System.out.print("enter starting x: ");
        int startX = scanner.nextInt();

        System.out.print("enter starting y: ");
        int startY = scanner.nextInt();

        System.out.print("enter number of safe blocks: ");
        int safeCount = scanner.nextInt();

        safeBlocks = new boolean[n][n];

        System.out.println("enter safe blocks:");
        for (int i = 0; i < safeCount; i++) {
            int x = scanner.nextInt();
            int y = scanner.nextInt();
            if (x >= 0 && x < n && y >= 0 && y < n) {
                safeBlocks[x][y] = true;
            } else {
                System.out.println("invalid");
            }
        }

        dp = new Double[n][n][m + 1];

        boolean initialSafe = safeBlocks[startX][startY];
        double result = island(startX, startY, 0, initialSafe ? 1 : 0);
        System.out.println("Drown probability:" + result);
    }

    private static double island(int x, int y, int step, int isSafe) {
        return move(x, y, step, isSafe);
    }

    private static double move(int x, int y, int step, int isSafe) {
        if (x < 0 || x >= n || y < 0 || y >= n) {
            if (isSafe == 1) {
                return 0.0;
            } else {
                return 1.0;
            }
        }

        if (step == m) {
            return 0.0;
        }

        if (dp[x][y][step] != null) {
            return dp[x][y][step];
        }

        if (safeBlocks[x][y]) {
            isSafe = 1;
        }

        double prob = 0.0;
        prob += move(x + 1, y, step + 1, isSafe);
        prob += move(x - 1, y, step + 1, isSafe);
        prob += move(x, y + 1, step + 1, isSafe);
        prob += move(x, y - 1, step + 1, isSafe);

        return dp[x][y][step] = prob / 4.0;
    }
}
