
import java.util.Scanner;
import java.util.Stack;

public class stackProblem {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int n = scanner.nextInt();
        int[] A = new int[n];

        for (int i = 0; i < n; i++) {
            A[i] = scanner.nextInt();
        }

        int[] R = solve(A);

        for (int x : R) {
            System.out.print(x + " ");
        }
        System.out.println();
    }

    public static int[] solve(int[] A) {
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
}
