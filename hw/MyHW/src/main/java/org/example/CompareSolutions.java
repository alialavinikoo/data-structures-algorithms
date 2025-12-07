package org.example;

import java.util.Arrays;
import java.util.Stack;

public class CompareSolutions {

    public static void main(String[] args) {
        int[][] testCases = {
                // ساده و پایه‌ای
                {5, 4, 3, 2, 1},
                {1, 2, 3, 4, 5},
                {5, 2, 1, 3, 6, 4, 7},
                {3, 3, 3, 3},
                {10},
                {5, 2, 6, 1, 7},
                {1000, 1, 2, 3, 2000, 1, 2, 3, 4000},
                {-5, -3, -10, -2, 0},
                {4, 1, 2, 1, 2, 1, 2},
                {100, 100, 100, 100, 100},

                // تست‌های دام‌دار
                {1, 2, 3, 100, 2, 3, 4},
                {1, 2, 2, 5, 2, 2, 2},
                {100, 1, 2, 3, 4, 5},
                {1, 2, 3, 10, 1, 2, 3, 10},
                {1, 2, 3, 4, 5, 1, 100},
                {1, 2, 2, 2, 1, 3},

                generateWave(10000)
        };

        int testCount = 1;

        for (int[] input : testCases) {
            int[] expected = originalBruteForce(input);
            int[] actual = optimizedWithStack(input);
            boolean passed = Arrays.equals(expected, actual);

            System.out.println("Test " + (testCount++) + ": " + (passed ? "✅ Passed" : "❌ Failed"));
            if (!passed) {
                System.out.println("Input:    " + Arrays.toString(input));
                System.out.println("Expected: " + Arrays.toString(expected));
                System.out.println("Actual:   " + Arrays.toString(actual));
            }
            System.out.println("-----------");
        }
    }

    // ✅ الگوریتم شما با حلقه
    public static int[] originalBruteForce(int[] A) {
        int n = A.length;
        int[] R = new int[n];
        for (int i = 0; i < n; i++) {
            int count = 0;
            for (int j = i - 1; j >= 0; j--) {
                if (A[j] >= A[i]) {
                    break;
                }
                if (A[j] < A[i]) {
                    count++;
                }
            }
            R[i] = count;
        }
        return R;
    }

    // ✅ الگوریتم بهینه با پشته
    public static int[] optimizedWithStack(int[] A) {
        int n = A.length;
        int[] R = new int[n];
        Stack<Integer> stack = new Stack<>();
        for (int i = 0; i < n; i++) {
            int count = 0;
            while (!stack.isEmpty()) {
                int index = stack.peek();
                if (A[i] <= A[index]) {
                    break;
                }
                count += R[index] + 1;
                stack.pop();
            }
            R[i] = count;
            stack.push(i);
        }
        return R;
    }

    // ⚙️ تولید آرایه صعودی
    public static int[] generateAscending(int n) {
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = i;
        return arr;
    }

    // ⚙️ تولید آرایه نزولی
    public static int[] generateDescending(int n) {
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) arr[i] = n - i;
        return arr;
    }

    // ⚙️ موج سینوسی: صعود تا 50 و سپس نزول تا 0
    public static int[] generateWave(int n) {
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            int mod = i % 100;
            arr[i] = mod < 50 ? mod : 100 - mod;
        }
        return arr;
    }
}
