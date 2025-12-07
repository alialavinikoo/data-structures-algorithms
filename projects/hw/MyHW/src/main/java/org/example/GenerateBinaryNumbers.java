

import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class GenerateBinaryNumbers {
    static void generatePrintBinary(int n) {
        Queue<String> q = new LinkedList<>();

        q.add("1");

        while (n-- > 0) {
            String s1 = q.poll();
            System.out.println(s1 + "0");

            q.add(s1 + "0");
            q.add(s1 + "1");
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int n = scanner.nextInt();
        generatePrintBinary(n);
    }
}