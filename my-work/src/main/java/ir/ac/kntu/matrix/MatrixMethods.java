package ir.ac.kntu.matrix;

import java.util.Arrays;

public class MatrixMethods {

    public static void main(String[] args) {

        MatrixMethods matrixMethods = new MatrixMethods();

        int[][] matrix1 = {{0, 2, 0, 0, 1},
                {0, 0, 4, 0, 0},
                {0, 77, 0, 0, 0},
                {0, 0, 0, 0, 0}};

        int[][] matrix2 = {{0, 0},
                {4, 0},
                {0, 0},
                {0, 0},
                {0, 5},
                {0, 0},
                {0, 9}};



        int[][] sparse1 = matrixMethods.sparseMatrix(matrix1, 4, 5);
        int[][] sparse2 = matrixMethods.sparseMatrix(matrix2, 7, 2);
        System.out.println(Arrays.deepToString(sparse1));
        System.out.println(Arrays.deepToString(sparse2));

    }

    public int[][] sparseMatrix(int[][] matrix, int row, int col) {
        int size = 0;
        for (int i = 0; i < row; i++) {
            for (int j = 0; j < col; j++) {
                if (matrix[i][j] != 0) {
                    size++;
                }
            }
        }
        int[][] sparse = new int[size][3];
        int k = 0;
        for (int i = 0; i < row; i++) {
            for (int j = 1; j < col; j++) {
                if (matrix[i][j] != 0) {
                    sparse[k][0] = i;
                    sparse[k][1] = j;
                    sparse[k][2] = matrix[i][j];
                    k++;
                }
            }
        }
        return sparse;
    }
}
